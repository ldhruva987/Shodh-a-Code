#!/bin/bash
# Usage: run.sh <JavaFileNameWithoutExtension> <inputString>

CLASS_NAME=$1      # e.g., Solution
INPUT=$2           # e.g., "5 10"

# Compile the Java file
if ! javac ${CLASS_NAME}.java 2> compile_error.txt; then
    echo "COMPILATION_ERROR"
    cat compile_error.txt
    exit 1
fi

# Run the compiled program with provided input
echo "$INPUT" | java $CLASS_NAME 2> runtime_error.txt
EXIT_CODE=$?

# Check runtime status
if [ $EXIT_CODE -ne 0 ]; then
    echo "RUNTIME_ERROR"
    cat runtime_error.txt
    exit 1
fi
