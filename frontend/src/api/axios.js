import axios from "axios";

const api = axios.create({
  baseURL: process.env.REACT_APP_API_BASE || "http://localhost:8080",
  headers: {
    "Content-Type": "application/json",
  },
  timeout: 15000,
});

api.interceptors.response.use(
  (res) => res,
  (err) => {
    const payload = {
      message: err.message,
      status: err.response?.status,
      data: err.response?.data,
    };
    return Promise.reject(payload);
  }
);

export default api;
