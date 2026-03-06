import { useEffect, useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";

import {
  Chart as ChartJS,
  ArcElement,
  Tooltip,
  Legend,
} from "chart.js";
import { Doughnut } from "react-chartjs-2";

ChartJS.register(ArcElement, Tooltip, Legend);

export default function UserDashboard() {
  const navigate = useNavigate();
  const user = JSON.parse(localStorage.getItem("user"));

  const currentYear = new Date().getFullYear();
  const [year, setYear] = useState(currentYear);

  const [status, setStatus] = useState(null);
  const [parties, setParties] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    if (!user) {
      navigate("/user/login");
      return;
    }
    loadDashboard();
  }, [year]);

  const loadDashboard = async () => {
    try {
      setLoading(true);

      const statusRes = await axios.get(
        `http://localhost:8989/api/auth/status/${user.id}/${year}`
      );

      const partyRes = await axios.get(
        "http://localhost:8989/api/auth/party"
      );

      setStatus(statusRes.data);
      setParties(partyRes.data || []);
    } catch {
      setStatus(null);
      setParties([]);
    } finally {
      setLoading(false);
    }
  };

  const handleVote = async (partyId) => {
    if (!window.confirm("Confirm your vote?")) return;

    try {
      const res = await axios.put(
        `http://localhost:8989/api/auth/vote/${user.id}/${year}`
      );
      alert(res.data.message);
      loadDashboard();
    } catch {
      alert("Voting failed");
    }
  };

  const logout = () => {
    localStorage.removeItem("user");
    navigate("/user/login");
  };

  if (loading) {
    return (
      <div className="min-h-screen flex items-center justify-center text-xl font-semibold">
        Loading dashboard...
      </div>
    );
  }

  const chartOptions = {
    cutout: "70%",
    plugins: {
      legend: {
        position: "bottom",
        labels: { boxWidth: 12 },
      },
    },
  };

  const activeChart = {
    labels: ["Active", "Inactive"],
    datasets: [
      {
        data: status?.isActive ? [1, 0] : [0, 1],
        backgroundColor: ["#22c55e", "#ef4444"],
        borderWidth: 0,
      },
    ],
  };

  const voteChart = {
    labels: ["Voted", "Not Voted"],
    datasets: [
      {
        data: status?.hasVoted ? [1, 0] : [0, 1],
        backgroundColor: ["#3b82f6", "#f59e0b"],
        borderWidth: 0,
      },
    ],
  };

  return (
    <div className="min-h-screen bg-gray-100 p-6">
      {/* HEADER */}
      <div className="bg-linear-to-r from-indigo-600 via-blue-500 to-sky-400 text-white p-6 rounded-xl shadow-lg mb-10 flex flex-wrap justify-between items-center">
        
        {/* LEFT: PROFILE IMAGE + NAME */}
        <div className="flex items-center gap-4">
          <img
            src={`http://localhost:8989/api/auth/user/image/${user.id}`}
            alt="Profile"
            className="w-14 h-14 rounded-full object-cover border-2 border-white shadow"
            onError={(e) => {
              e.target.src =
                `https://ui-avatars.com/api/?name=${user.name}&background=2563eb&color=fff`;
            }}
          />

          <h1 className="text-3xl font-bold">
            Welcome, {user.name}
          </h1>
        </div>

        {/* RIGHT: ACTIONS */}
        <div className="flex gap-3 mt-4 md:mt-0">
          <select
            value={year}
            onChange={(e) => setYear(Number(e.target.value))}
            className="text-black px-4 py-2 rounded-lg"
          >
            {[currentYear, currentYear - 1, currentYear - 2].map((y) => (
              <option key={y} value={y}>{y}</option>
            ))}
          </select>

          <button
            onClick={() => navigate("/user/profile")}
            className="bg-white text-black px-4 py-2 rounded-lg font-semibold"
          >
            Profile
          </button>

          <button
            onClick={logout}
            className="bg-red-500 px-4 py-2 rounded-lg"
          >
            Logout
          </button>
        </div>
      </div>

      {/* STATUS CARDS */}
      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-10">
        <Stat title="Election Year" value={year} />
        <Stat
          title="Active Status"
          value={status?.isActive ? "Active" : "Inactive"}
          color={status?.isActive ? "text-green-600" : "text-red-600"}
        />
        <Stat
          title="Voting Status"
          value={status?.hasVoted ? "Voted" : "Not Voted"}
          color={status?.hasVoted ? "text-blue-600" : "text-orange-500"}
        />
      </div>

      {/* CHARTS */}
      <div className="grid grid-cols-1 md:grid-cols-2 gap-6 mb-12">
        <ChartBox title="Active Status">
          <div className="w-48 mx-auto">
            <Doughnut data={activeChart} options={chartOptions} />
          </div>
        </ChartBox>

        <ChartBox title="Voting Status">
          <div className="w-48 mx-auto">
            <Doughnut data={voteChart} options={chartOptions} />
          </div>
        </ChartBox>
      </div>

      {/* PARTIES */}
      <div className="bg-white rounded-xl shadow p-6">
        <h2 className="text-2xl font-bold mb-6">
          🏛️ Political Parties
        </h2>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          {parties.map((p) => (
            <div
              key={p.id}
              className="flex justify-between items-center border rounded-lg p-4 hover:shadow-md transition"
            >
              <span className="font-semibold text-lg">
                {p.partyName}
              </span>

              <button
                onClick={() => handleVote(p.id)}
                disabled={!status?.isActive || status?.hasVoted}
                className={`px-5 py-2 rounded-lg text-white transition ${
                  !status?.isActive || status?.hasVoted
                    ? "bg-gray-400 cursor-not-allowed"
                    : "bg-indigo-600 hover:bg-indigo-700"
                }`}
              >
                Vote
              </button>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
}


function Stat({ title, value, color = "text-gray-800" }) {
  return (
    <div className="bg-white rounded-xl shadow p-6 text-center hover:scale-105 transition">
      <h3 className="text-gray-500 mb-2 font-semibold">{title}</h3>
      <p className={`text-2xl font-bold ${color}`}>{value}</p>
    </div>
  );
}

function ChartBox({ title, children }) {
  return (
    <div className="bg-white rounded-xl shadow p-6 text-center">
      <h3 className="font-semibold mb-4">{title}</h3>
      {children}
    </div>
  );
}
