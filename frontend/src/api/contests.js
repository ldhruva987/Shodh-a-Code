import api from "./axios";

export const getContestById = async (contestId) => {
  if (!contestId) throw { message: "missing contestId" };
  const resp = await api.get(`/api/contests/${encodeURIComponent(contestId)}`);
  return resp.data;
};

export const getLeaderboard = async (contestId) => {
  const response = await api.get(`/contests/${contestId}/leaderboard`);
  return response.data;
};