package com.shodhacode.backend.service.Impl;

import com.shodhacode.backend.dto.JudgeResult;
import com.shodhacode.backend.model.Problem;
import com.shodhacode.backend.model.Submission;
import com.shodhacode.backend.repository.ProblemRepository;
import com.shodhacode.backend.service.JudgeService;
import org.springframework.stereotype.Service;

import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class JudgeServiceImpl implements JudgeService {

    private final ProblemRepository problemRepository;

    public JudgeServiceImpl(ProblemRepository problemRepository) {
        this.problemRepository = problemRepository;
    }

    @Override
    public JudgeResult runSubmission(Submission submission) {
        Problem problem = problemRepository.findById(submission.getProblem().getId())
                .orElseThrow(() -> new RuntimeException("Problem not found"));

        try {
            boolean allPassed = true;
            StringBuilder outputLog = new StringBuilder();
            StringBuilder perTestcaseJson = new StringBuilder("["); // JSON-style array

            for (var testCase : problem.getTestCases()) {
                String output = runCodeInDocker(submission.getCode(), testCase.getInputData());
                System.out.println("jagan");
                System.out.print(output);

                String actual = normalize(output);
                String expected = normalize(testCase.getExpectedOutput());

                boolean passed = actual.equals(expected);

                if (!passed) {
                    allPassed = false;
                }
                outputLog.append("Input: ").append(testCase.getInputData()).append("\n")
                        .append("Expected: ").append(testCase.getExpectedOutput()).append("\n")
                        .append("Output: ").append(output).append("\n")
                        .append("Result: ").append(passed ? "PASSED" : "FAILED").append("\n\n");

                // Append to per-testcase JSON
                perTestcaseJson.append("{")
                        .append("\"input\":\"").append(testCase.getInputData().replace("\n","\\n")).append("\",")
                        .append("\"expected\":\"").append(testCase.getExpectedOutput()).append("\",")
                        .append("\"actual\":\"").append(output.trim()).append("\",")
                        .append("\"status\":\"").append(passed ? "PASSED" : "FAILED").append("\"")
                        .append("},");
            }

            if (perTestcaseJson.charAt(perTestcaseJson.length() - 1) == ',') {
                perTestcaseJson.deleteCharAt(perTestcaseJson.length() - 1);
            }
            perTestcaseJson.append("]");

            return new JudgeResult(allPassed ? "ACCEPTED" : "WRONG_ANSWER",
                    outputLog.toString(), null, perTestcaseJson.toString());

        } catch (Exception e) {
            return new JudgeResult("ERROR", null, e.getMessage(), null);
        }
    }

    private String runCodeInDocker(String code, String input) throws Exception {
        Path tempDir = Files.createTempDirectory("judge");
        Path codeFile = tempDir.resolve("Solution.java");
        Files.writeString(codeFile, code);

        // Step 1: Compile
        ProcessBuilder compilePb = new ProcessBuilder(
                "docker", "run", "--rm",
                "-v", tempDir.toAbsolutePath() + ":/app",
                "shodh-judge",
                "javac", "Solution.java"
        );
        compilePb.redirectErrorStream(true);
        Process compileProcess = compilePb.start();
        String compileOutput = new String(compileProcess.getInputStream().readAllBytes());
        int compileExit = compileProcess.waitFor();

        if (compileExit != 0) {
            throw new RuntimeException("Compilation failed: " + compileOutput);
        }

        // Step 2: Run
        ProcessBuilder runPb = new ProcessBuilder(
                "docker", "run", "--rm",
                "-v", tempDir.toAbsolutePath() + ":/app",
                "shodh-judge",
                "java", "Solution"
        );
        runPb.redirectErrorStream(true);
        Process runProcess = runPb.start();

        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(runProcess.getOutputStream()))) {
            writer.write(input);
            writer.flush();
        }

        String output = new String(runProcess.getInputStream().readAllBytes());
        int runExit = runProcess.waitFor();

        if (runExit != 0) {
            throw new RuntimeException("Execution failed: " + output);
        }

        return output;
    }

    // Normalization method
    private String normalize(String s) {
        return s.strip()
                .replaceAll("\\r\\n", "\n")   // normalize Windows newlines
                .replaceAll("\\s+", " ");     // collapse multiple spaces
    }
}
