export const getUser = () =>
  JSON.parse(localStorage.getItem("user"));

export const getAdmin = () =>
  JSON.parse(localStorage.getItem("admin"));

export const logoutUser = () =>
  localStorage.removeItem("user");

export const logoutAdmin = () =>
  localStorage.removeItem("admin");
