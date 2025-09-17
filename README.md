# Shodh-a-Code
Project for Shodh AI


##Overview

* Shodh-a-Code is a full-stack coding contest platform built as part of an end-to-end systems engineering assessment.
* It allows users to:
* 
* Join a contest using a Contest ID and username
* 
* View problems with detailed statements & examples
* 
* Write and submit code in a live editor with language selection
* 
* Receive real-time judging results (Accepted, Wrong Answer, etc.)
* 
* View detailed per-testcase results
* 
* Compete on a live leaderboard
* 
* The backend securely compiles and runs code inside Docker containers, while the frontend provides a clean, real-time contest experience.
* 
##Tech Stack

* Backend: Spring Boot (REST API, JPA/Hibernate, H2/MySQL)
* 
* Code Judge: Dockerized execution environment (shodh-judge) with JDK runtime
* 
* Frontend: React + TailwindCSS + Monaco Editor
* 
* DevOps: Docker, docker-compose for full-stack setup

## Setup Instructions
1. Clone Repo
   git clone https://github.com/<your-username>/Shodh-a-Code.git
   cd Shodh-a-Code

2. Build Judge Docker Image

From the backend folder where the judge Dockerfile resides:

docker build -t shodh-judge .

3. Run with Docker Compose (recommended)

At the project root:

docker-compose up --build


This will:

Start backend on http://localhost:8080

Start frontend on http://localhost:3000

4. Run Separately (optional)

Backend

cd backend
./mvnw spring-boot:run


Frontend

cd frontend
npm install
npm start

## API Endpoints

### Contest

* GET /api/contests/{contestId} → Fetch contest details (problems, metadata).
* 
* GET /api/contests/{contestId}/leaderboard → Fetch live leaderboard.

### Submissions

POST /api/submissions
Accepts submission JSON:

{
"username": "alice",
"contestId": 1,
"problemId": 1,
"language": "java",
"code": "public class Solution { ... }"
}


Returns a Submission object with status.

GET /api/submissions/{id}
Fetch submission status and results (Accepted, Wrong Answer, etc.) with per-testcase details.

## Frontend Features

### Join Page:

Enter Contest ID and Username to join.

Contest Page:

Problem Tabs: Switch between multiple problems in a contest.

Left Panel: Problem statement, description, sample input/output.

Right Panel: Language selector, Monaco code editor, and submit button.

Submission Results: Per-testcase results (✅ Passed / ❌ Failed).

Leaderboard: Live leaderboard under problems, refreshes automatically.

## Design Choices & Justification

* Backend

Used Spring Boot REST API with clean entity models (Contest, Problem, TestCase, Submission, User).

Judging handled by Dockerized executor to ensure isolation and fairness.

Stored per-testcase results as JSON (perTestcaseJson) → enables rich UI feedback.

* Frontend

Chose React for fast prototyping and state management with hooks.

Used Monaco Editor for rich coding experience.

Problem & editor split into left/right panels for clarity.

Periodic polling used to simulate live updates (submissions every 2-3s, leaderboard every 15-30s).

* DevOps

Judge execution in Docker to sandbox user code.

docker-compose for one-command local deployment.

Image tagged as shodh-judge to simplify backend ProcessBuilder calls.

* ⚡ Challenges & Trade-offs

Code isolation: Docker run incurs overhead, but ensures safety.

Whitespace sensitivity: Needed output normalization to avoid false Wrong Answers.

Asynchronous submissions: Simplified to synchronous execution for prototype, but architecture supports async queue.

Cross-platform paths: Extra care for Windows volume mounting (-v host:container).

*  Sample Data

Preloaded via SQL migrations:

2 contests (September Challenge, October Challenge)

3 problems each

Multiple testcases (hidden + visible)

4 sample users (alice, bob, charlie, diana)

## Evaluation Checklist

1. [ ] End-to-end working implementation
2. [ ] Backend REST API with Docker-based judge
3. [ ] Frontend React UI with editor, problems, leaderboard
4. [ ] docker-compose setup
5. [ ] Documentation of design choices

📸 Screenshots

(add screenshots of join page, contest page with editor, submission results, leaderboard)

👨‍💻 Author

Built by Varahala babu Lagudu as part of the Shodh-a-Code engineering challenge.