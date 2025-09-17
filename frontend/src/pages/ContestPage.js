import React, { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { getContestById, getLeaderboard } from "../api/contests";
import { submitSolution, getSubmissionStatus } from "../api/submissions";
import Editor from "@monaco-editor/react";

const ContestPage = () => {
  const { contestId } = useParams();
  const username = localStorage.getItem("username");

  const [contest, setContest] = useState(null);
  const [selectedProblem, setSelectedProblem] = useState(null);
  const [language, setLanguage] = useState("java");
  const [code, setCode] = useState("// Write your solution here...");
  const [submissionId, setSubmissionId] = useState(null);
  const [testResults, setTestResults] = useState(null);
  const [leaderboard, setLeaderboard] = useState([]);

  useEffect(() => {
    const fetchContest = async () => {
      try {
        const data = await getContestById(contestId);
        setContest(data);
        if (data.problems?.length > 0) {
          setSelectedProblem(data.problems[0]);
        }
      } catch (err) {
        console.error("Failed to load contest:", err);
      }
    };
    fetchContest();
  }, [contestId]);

  // Load leaderboard every 15s
  useEffect(() => {
    const fetchBoard = async () => {
      try {
        const data = await getLeaderboard(contestId);
        setLeaderboard(data);
      } catch (err) {
        console.error("Leaderboard fetch failed");
      }
    };
    fetchBoard();
    const interval = setInterval(fetchBoard, 15000);
    return () => clearInterval(interval);
  }, [contestId]);

  useEffect(() => {
    if (!submissionId) return;
    const interval = setInterval(async () => {
      try {
        const result = await getSubmissionStatus(submissionId);
        if (result.status !== "Pending" && result.status !== "Running") {
          setTestResults(result);
          clearInterval(interval);
        }
      } catch (err) {
        console.error("Error fetching submission status");
      }
    }, 3000);
    return () => clearInterval(interval);
  }, [submissionId]);

  const handleSubmit = async () => {
    if (!selectedProblem) return;
    try {
      const payload = {
        contestId,
        problemId: selectedProblem.id,
        username,
        language,
        code,
      };
      const response = await submitSolution(payload);
      setSubmissionId(response.submissionId);
      setTestResults(null); // clear old results
    } catch (err) {
      alert("Submission failed");
    }
  };

  if (!contest || !selectedProblem) return <p>Loading...</p>;

  return (
    <div style={{ padding: "20px" }}>
      {/* Problem Tabs */}
      <div style={{ marginBottom: "15px" }}>
        {contest.problems.map((problem, idx) => (
          <button
            key={problem.id}
            onClick={() => {
              setSelectedProblem(problem);
              setCode("// Write your solution here...");
              setTestResults(null);
            }}
            style={{
              marginRight: "10px",
              padding: "8px 12px",
              backgroundColor:
                selectedProblem.id === problem.id ? "#4caf50" : "#ccc",
              color: "white",
              border: "none",
              cursor: "pointer",
            }}
          >
            Problem {idx + 1}
          </button>
        ))}
      </div>

      <div style={{ display: "flex", marginBottom: "20px" }}>
        <div style={{ flex: 2, paddingRight: "20px", borderRight: "1px solid #ddd" }}>
          <h2>{selectedProblem.title}</h2>
          <p>{selectedProblem.description}</p>

          <h4>Sample Input</h4>
          <pre style={{ background: "#f5f5f5", padding: "10px" }}>
            {selectedProblem.inputSample}
          </pre>

          <h4>Sample Output</h4>
          <pre style={{ background: "#f5f5f5", padding: "10px" }}>
            {selectedProblem.outputSample}
          </pre>
        </div>

        <div style={{ flex: 3, paddingLeft: "20px" }}>
          <div style={{ marginBottom: "10px" }}>
            <label style={{ marginRight: "10px" }}>Select Language: </label>
            <select
              value={language}
              onChange={(e) => setLanguage(e.target.value)}
            >
              <option value="java">Java</option>
              <option value="cpp">C++</option>
              <option value="python">Python</option>
            </select>
          </div>

          <Editor
            height="400px"
            language={language === "cpp" ? "cpp" : language}
            value={code}
            onChange={(val) => setCode(val || "")}
            theme="vs-dark"
          />

          <button
            onClick={handleSubmit}
            style={{
              marginTop: "10px",
              padding: "10px",
              background: "blue",
              color: "white",
              border: "none",
              cursor: "pointer",
            }}
          >
            Submit
          </button>

          {/* Test Results */}
          {testResults && (
            <div style={{ marginTop: "15px" }}>
              <h4>Submission Results</h4>
              <p><b>Status:</b> {testResults.status}</p>
              {testResults.perTestcaseJson && (
                <pre style={{ background: "#eee", padding: "10px" }}>
                  {testResults.perTestcaseJson}
                </pre>
              )}
              {testResults.error && (
                <pre style={{ color: "red" }}>{testResults.error}</pre>
              )}
            </div>
          )}
        </div>
      </div>

      {/* Leaderboard (Bottom Full Width) */}
      <div>
        <h3>Leaderboard</h3>
        <table border="1" cellPadding="8">
          <thead>
            <tr>
              <th>Rank</th>
              <th>User</th>
              <th>Score</th>
            </tr>
          </thead>
          <tbody>
            {leaderboard.map((entry, idx) => (
              <tr key={idx}>
                <td>{idx + 1}</td>
                <td>{entry.username}</td>
                <td>{entry.score}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
};

export default ContestPage;
