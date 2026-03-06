import api from "./api";

// AUTH
export const registerAdmin = (data) =>
  api.post("/admin/register", data);

export const loginAdmin = (data) =>
  api.post("/admin/login", data);

// USERS
export const getUsers = () =>
  api.get("/admin/users");

// PARTY
export const addParty = (data) =>
  api.post("/admin/party", data);

export const deleteParty = (id) =>
  api.delete(`/admin/party/${id}`);

// YEAR STATUS
export const addYearStatus = (data) =>
  api.post("/admin/yearStatus", data);
