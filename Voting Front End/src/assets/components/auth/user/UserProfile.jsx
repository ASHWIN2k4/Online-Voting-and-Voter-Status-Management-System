import { useEffect, useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";

export default function UserProfile() {
  const navigate = useNavigate();
  const storedUser = JSON.parse(localStorage.getItem("user"));

  const [form, setForm] = useState({
    name: "",
    phone: "",
    gender: "",
    dob: "",
    image: null,
  });

  const [loading, setLoading] = useState(false);

  useEffect(() => {
    if (!storedUser) {
      navigate("/user/login");
      return;
    }

    setForm({
      name: storedUser.name || "",
      phone: storedUser.phone || "",
      gender: storedUser.gender || "",
      dob: storedUser.dob ? storedUser.dob.substring(0, 10) : "",
      image: null,
    });
  }, []);

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleUpdate = async (e) => {
    e.preventDefault();
    setLoading(true);

    try {
      const formData = new FormData();
      formData.append("name", form.name);
      formData.append("phone", form.phone);
      formData.append("gender", form.gender);
      formData.append("dob", form.dob);

      if (form.image) {
        formData.append("image", form.image);
      }

      await axios.put(
        `http://localhost:8989/api/auth/update/${storedUser.id}`,
        formData,
        {
          headers: {
            "Content-Type": "multipart/form-data",
          },
        }
      );

      alert("Profile updated successfully");
      navigate("/user/dashboard");
    } catch (err) {
      console.error(err);
      alert("Update failed");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen bg-gray-100 flex items-center justify-center p-6">
      <form
        onSubmit={handleUpdate}
        className="bg-white w-full max-w-md p-8 rounded-xl shadow-lg"
      >
        <h2 className="text-2xl font-bold text-center mb-6">
          Update Profile
        </h2>

        {/* NAME */}
        <input
          type="text"
          name="name"
          value={form.name}
          onChange={handleChange}
          placeholder="Name"
          required
          className="w-full mb-4 px-4 py-2 border rounded-lg"
        />

        {/* PHONE */}
        <input
          type="text"
          name="phone"
          value={form.phone}
          onChange={handleChange}
          placeholder="Phone"
          required
          className="w-full mb-4 px-4 py-2 border rounded-lg"
        />

        {/* DOB */}
        <input
          type="date"
          name="dob"
          value={form.dob}
          onChange={handleChange}
          required
          className="w-full mb-4 px-4 py-2 border rounded-lg"
        />

        {/* FILE UPLOAD (FIXED & CLICKABLE) */}
        <div className="mb-4">
          <label className="block text-sm font-medium mb-2">
            Profile Image
          </label>

          <div className="flex items-center gap-4">
            <label className="cursor-pointer bg-gray-100 px-4 py-2 rounded-lg border hover:bg-gray-200">
              Choose File
              <input
                type="file"
                accept="image/*"
                className="hidden"
                onChange={(e) =>
                  setForm({ ...form, image: e.target.files[0] })
                }
              />
            </label>

            {form.image && (
              <span className="text-sm text-gray-600">
                {form.image.name}
              </span>
            )}
          </div>
        </div>

        {/* GENDER */}
        <select
          name="gender"
          value={form.gender}
          onChange={handleChange}
          required
          className="w-full mb-6 px-4 py-2 border rounded-lg"
        >
          <option value="">Select Gender</option>
          <option value="MALE">Male</option>
          <option value="FEMALE">Female</option>
          <option value="OTHER">Other</option>
        </select>

        {/* BUTTONS */}
        <button
          type="submit"
          disabled={loading}
          className="w-full bg-blue-600 text-white py-2 rounded-lg hover:bg-blue-700 disabled:opacity-60"
        >
          {loading ? "Updating..." : "Update Profile"}
        </button>

        <button
          type="button"
          onClick={() => navigate("/user/dashboard")}
          className="w-full mt-4 border py-2 rounded-lg"
        >
          Cancel
        </button>
      </form>
    </div>
  );
}
