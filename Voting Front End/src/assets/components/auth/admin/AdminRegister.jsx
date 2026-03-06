import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import axios from "axios";
import adminImg from "../../../Admin_Register.jpg";

export default function AdminRegister() {
  const navigate = useNavigate();

  const [form, setForm] = useState({
    name: "",
    email: "",
    phone: "",
    password: "",
  });

  const [loading, setLoading] = useState(false);

  const handleChange = (e) =>
    setForm({ ...form, [e.target.name]: e.target.value });

  const handleRegister = async (e) => {
    e.preventDefault();
    setLoading(true);

    try {
      const res = await axios.post(
        "http://localhost:8989/admin/register",
        form
      );

      if (!res.data.success) {
        alert(res.data.message || "Admin register failed");
        return;
      }

      alert("Admin registered successfully");
      navigate("/admin/login");
    } catch (err) {
      alert(err.response?.data?.message || "Server error");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen flex items-center justify-center bg-linear-to-br from-slate-900 to-gray-800 px-4">
      <div className="bg-white rounded-2xl shadow-2xl overflow-hidden w-full max-w-5xl grid grid-cols-1 md:grid-cols-2">

        <div className="hidden md:flex items-center justify-center bg-gray-100 p-6">
          <img
            src={adminImg}
            alt="Admin Register"
            className="w-full h-full object-contain"
          />
        </div>

        <div className="p-10">
          <h2 className="text-3xl font-bold text-gray-800 mb-2">
            Admin Registration
          </h2>
          <p className="text-gray-500 mb-8">
            Create admin account to manage elections
          </p>

          <form onSubmit={handleRegister} className="space-y-4">
            <input
              name="name"
              placeholder="Admin Name"
              onChange={handleChange}
              required
              className="w-full px-4 py-3 border rounded-lg focus:ring-2 focus:ring-red-500 outline-none"
            />

            <input
              type="email"
              name="email"
              placeholder="Email Address"
              onChange={handleChange}
              required
              className="w-full px-4 py-3 border rounded-lg focus:ring-2 focus:ring-red-500 outline-none"
            />

            <input
              name="phone"
              placeholder="Phone Number"
              onChange={handleChange}
              required
              className="w-full px-4 py-3 border rounded-lg focus:ring-2 focus:ring-red-500 outline-none"
            />

            <input
              type="password"
              name="password"
              placeholder="Password"
              onChange={handleChange}
              required
              className="w-full px-4 py-3 border rounded-lg focus:ring-2 focus:ring-red-500 outline-none"
            />

            <button
              type="submit"
              disabled={loading}
              className="w-full bg-red-600 hover:bg-red-700 text-white py-3 rounded-lg font-semibold transition disabled:opacity-60"
            >
              {loading ? "Registering..." : "Register Admin"}
            </button>
          </form>

          <p className="text-center mt-6 text-sm text-gray-600">
            Already an admin?
            <Link
              to="/admin/login"
              className="text-red-600 font-semibold ml-1 hover:underline"
            >
              Login
            </Link>
          </p>
        </div>
      </div>
    </div>
  );
}
