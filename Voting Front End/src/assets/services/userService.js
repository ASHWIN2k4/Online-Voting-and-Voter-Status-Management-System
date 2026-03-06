import api from "./api";

// AUTH
export const registerUser = (data) =>
  api.post("/api/auth/register", data);

export const loginUser = (data) =>
  api.post("/api/auth/login", data);

// PROFILE
export const updateProfile = (id, data) =>
  api.put(`/api/auth/update/${id}`, data);

// DASHBOARD
export const getStatus = (userId, year) =>
  api.get(`/api/auth/status/${userId}/${year}`);

export const getParties = () =>
  api.get("/api/auth/party");

export const vote = (userId, year) =>
  api.put(`/api/auth/vote/${userId}/${year}`);
