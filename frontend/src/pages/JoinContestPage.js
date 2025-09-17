import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { getContestById } from "../api/contests";

export default function JoinContestPage() {
  const navigate = useNavigate();
  const [contestId, setContestId] = useState("");
  const [username, setUsername] = useState(() => localStorage.getItem("username") || "");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  const handleJoin = async (e) => {
    e?.preventDefault();
    setError(null);

    const trimmedContestId = String(contestId).trim();
    const trimmedUsername = String(username).trim();

    if (!trimmedContestId) {
      setError("Please enter a Contest ID.");
      return;
    }
    if (!trimmedUsername) {
      setError("Please enter a Username.");
      return;
    }

    setLoading(true);
    try {
      await getContestById(trimmedContestId);
      localStorage.setItem("username", trimmedUsername);

      navigate(`/contests/${encodeURIComponent(trimmedContestId)}`);
    } catch (err) {
      // err is normalized in axios interceptor { message, status, data }
      if (err?.status === 404) {
        setError(`Contest ID ${trimmedContestId} not found (404).`);
      } else if (err?.status) {
        setError(`Server returned ${err.status}: ${err.data?.message || err.message}`);
      } else {
        setError(`Network / request error: ${err.message || "unknown"}`);
      }
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen flex items-center justify-center p-6 bg-slate-50">
      <form
        onSubmit={handleJoin}
        className="w-full max-w-md bg-white rounded-xl shadow p-6 space-y-4"
        aria-labelledby="join-heading"
      >
        <h1 id="join-heading" className="text-xl font-semibold">
          Join a Shodh-a-Code Contest
        </h1>

        <div>
                  <label className="block text-sm font-medium mb-1">Username</label>
                  <input
                    type="text"
                    value={username}
                    onChange={(e) => setUsername(e.target.value)}
                    className="w-full border rounded px-3 py-2"
                    placeholder="Your username (e.g. alice)"
                    aria-label="Username"
                  />
                </div>

        <div>
          <label className="block text-sm font-medium mb-1">Contest ID</label>
          <input
            type="text"
            value={contestId}
            onChange={(e) => setContestId(e.target.value)}
            className="w-full border rounded px-3 py-2"
            placeholder="e.g. 1"
            aria-label="Contest ID"
          />
        </div>

        {error && <div className="text-sm text-red-600">{error}</div>}

        <div className="flex items-center justify-end gap-3">
          <button
            type="button"
            onClick={() => {
              setContestId("");
              setUsername(localStorage.getItem("username") || "");
              setError(null);
            }}
            className="px-3 py-2 border rounded"
            disabled={loading}
          >
            Reset
          </button>

          <button
            type="submit"
            className="px-4 py-2 rounded bg-indigo-600 text-white disabled:opacity-60"
            disabled={loading}
          >
            {loading ? "Checking..." : "Join Contest"}
          </button>
        </div>

        <p className="text-xs text-slate-500">
          Tip: enter Contest ID (e.g. <strong>1</strong> or <strong>2</strong>) and a username. The
          page checks that the contest exists before continuing.
        </p>
      </form>
    </div>
  );
}
