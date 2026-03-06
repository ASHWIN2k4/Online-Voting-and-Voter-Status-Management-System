import { Routes, Route } from "react-router-dom";

import UserDashboard from "./assets/components/auth/user/UserDashboard";
import UserLogin from "./assets/components/auth/user/UserLogin";
import UserRegister from "./assets/components/auth/user/UserRegister";

import AdminDashboard from "./assets/components/auth/admin/AdminDashboard";
import AdminLogin from "./assets/components/auth/admin/AdminLogin";
import AdminRegister from "./assets/components/auth/admin/AdminRegister";

import UserProfile from "./assets/components/auth/user/UserProfile";


function App() {
  return (
    <Routes>
      <Route path="/" element={<UserLogin />} />

      {/* USER */}
      <Route path="/user/dashboard" element={<UserDashboard />} />
      <Route path="/user/login" element={<UserLogin />} />
      <Route path="/user/register" element={<UserRegister />} />

      {/* ADMIN */}
     <Route path="/admin/dashboard" element={<AdminDashboard />} />
      <Route path="/admin/login" element={<AdminLogin />} />
      <Route path="/admin/register" element={<AdminRegister />} />

<Route path="/user/profile" element={<UserProfile />} />
</Routes>
  );
}

export default App;