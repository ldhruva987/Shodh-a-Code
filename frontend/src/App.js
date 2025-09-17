// src/App.js
import React from "react";
import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import JoinContestPage from "./pages/JoinContestPage";
import ContestPage from "./pages/ContestPage"; // your contest page implementation

function App() {
  return (
    <Router>
      <Routes>
        <Route path="/" element={<JoinContestPage />} />
        <Route path="/contests/:contestId" element={<ContestPage />} />
      </Routes>
    </Router>
  );
}

export default App;
