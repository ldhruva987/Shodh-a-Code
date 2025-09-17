import api from "./axios";

export const submitSolution = async (submission) => {
  const response = await api.post("/api/submissions", submission);
  return response.data;
};

export const getSubmissionStatus = async (submissionId) => {
  const response = await api.get(`/api/submissions/${submissionId}`);
  return response.data;
};