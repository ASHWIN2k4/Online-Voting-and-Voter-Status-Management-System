import { useEffect, useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";

export default function AdminDashboard() {
  const navigate = useNavigate();
  const admin = JSON.parse(localStorage.getItem("admin"));

  const [users, setUsers] = useState([]);
  const [parties, setParties] = useState([]);
  const [partyName, setPartyName] = useState("");

  const [editPartyId, setEditPartyId] = useState(null);
  const [editPartyName, setEditPartyName] = useState("");

  const [year, setYear] = useState(new Date().getFullYear());
  const [selectedUser, setSelectedUser] = useState("");

  /* AUTH CHECK */
  useEffect(() => {
    if (!admin) {
      navigate("/admin/login");
      return;
    }
    fetchUsers();
    fetchParties();
    // eslint-disable-next-line
  }, []);


  const fetchUsers = async () => {
    const res = await axios.get("http://localhost:8989/admin/users");
    setUsers(res.data);
  };

  const fetchParties = async () => {
    const res = await axios.get("http://localhost:8989/api/auth/party");
    setParties(res.data);
  };

  /* PARTY */

 const addParty = async () => {
  if (!partyName) return alert("Enter party name");

  try {
    await axios.post(
  "http://localhost:8989/admin/party",
  {
    partyName,
    adminId: admin.id
  },
  {
    headers: {
      "Content-Type": "application/json",
    },
  }
);


    setPartyName("");
    fetchParties();
  } catch (err) {
 console.error(err.response?.data || err);
     alert("Failed to add party");
  }
};

console.log("ADMIN FROM STORAGE:", admin);
/* DELETE & UPDATE PARTY */
  const deleteParty = async (id) => {
  if (!window.confirm("Delete this party?")) return;

  try {
    await axios.delete(`http://localhost:8989/admin/party/${id}`);
    fetchParties();
  } catch (err) {
    alert("Failed to delete party");
  }
};

const updateParty = async (id) => {
  if (!editPartyName) return alert("Enter party name");

  try {
    await axios.put(
      `http://localhost:8989/admin/party/${id}?partyName=${editPartyName}`
    );

    setEditPartyId(null);
    setEditPartyName("");
    fetchParties();
  } catch (err) {
    alert("Failed to update party");
  }
};


  /* YEAR STATUS  */

  const addYearStatus = async () => {
    if (!selectedUser) return alert("Select user");

    await axios.post("http://localhost:8989/admin/yearStatus", {
      userId: selectedUser,
      year,
      isActive: true,
    });

    alert(`User activated for year ${year}`);
  };

  /* LOGOUT */
  const logout = () => {
    localStorage.removeItem("admin");
    navigate("/admin/login");
  };


  return (
    <div className="min-h-screen bg-gray-100 p-6">
      {/* HEADER */}
      <div className="flex justify-between items-center mb-8">
        <h1 className="text-3xl font-bold">Admin Dashboard</h1>
        <button
          onClick={logout}
          className="bg-red-600 text-white px-5 py-2 rounded-lg"
        >
          Logout
        </button>
      </div>

      {/* STATS */}
      <div className="grid grid-cols-1 md:grid-cols-3 gap-6 mb-10">
        <StatCard title="Total Users" value={users.length} />
        <StatCard title="Total Parties" value={parties.length} />
        <StatCard title="Election Year" value={year} />
      </div>

      {/* USERS */}
      <Section title="👥 Registered Users">
        <table className="w-full border">
          <thead className="bg-gray-200">
            <tr>
              <th className="p-2 border">ID</th>
              <th className="p-2 border">Name</th>
              <th className="p-2 border">Email</th>
            </tr>
          </thead>
          <tbody>
            {users.map((u) => (
              <tr key={u.id} className="text-center">
                <td className="border p-2">{u.id}</td>
                <td className="border p-2">{u.name}</td>
                <td className="border p-2">{u.email}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </Section>

      {/* YEAR STATUS */}
      <Section title="📅 Activate User for Election Year">
        <div className="flex gap-4 flex-wrap">
          <select
            className="border p-3 rounded"
            onChange={(e) => setSelectedUser(e.target.value)}
          >
            <option value="">Select User</option>
            {users.map((u) => (
              <option key={u.id} value={u.id}>
                {u.name}
              </option>
            ))}
          </select>

          <input
            type="number"
            value={year}
            onChange={(e) => setYear(e.target.value)}
            className="border p-3 rounded"
          />

          <button
            onClick={addYearStatus}
            className="bg-blue-600 text-white px-6 py-3 rounded"
          >
            Activate
          </button>
        </div>
      </Section>

      {/* PARTIES */}
      <Section title="🏛️ Political Parties">
        <div className="flex gap-4 mb-6">
          <input
            value={partyName}
            onChange={(e) => setPartyName(e.target.value)}
            placeholder="Enter party name"
            className="border p-3 rounded w-64"
          />

          <button
            onClick={addParty}
            className="bg-green-600 text-white px-6 py-3 rounded"
          >
            Add Party
          </button>
        </div>

        <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
          {parties.map((p) => (
            <div
              key={p.id}
              className="border p-4 rounded flex justify-between items-center"
            >
              {editPartyId === p.id ? (
                <input
                  value={editPartyName}
                  onChange={(e) => setEditPartyName(e.target.value)}
                  className="border p-2 rounded"
                />
              ) : (
                <span className="font-semibold">{p.partyName}</span>
              )}

              <div className="flex gap-2">
                {editPartyId === p.id ? (
                  <button
                    onClick={() => updateParty(p.id)}
                    className="bg-blue-600 text-white px-3 py-1 rounded"
                  >
                    Save
                  </button>
                ) : (
                  <button
                    onClick={() => {
                      setEditPartyId(p.id);
                      setEditPartyName(p.partyName);
                    }}
                    className="bg-yellow-500 text-white px-3 py-1 rounded"
                  >
                    Edit
                  </button>
                )}

                <button
                  onClick={() => deleteParty(p.id)}
                  className="bg-red-600 text-white px-3 py-1 rounded"
                >
                  Delete
                </button>
              </div>
            </div>
          ))}
        </div>
      </Section>
    </div>
  );
}

/*  COMPONENTS  */

function StatCard({ title, value }) {
  return (
    <div className="bg-white rounded-xl shadow p-6 text-center">
      <h3 className="text-gray-500 mb-2">{title}</h3>
      <p className="text-3xl font-bold">{value}</p>
    </div>
  );
}

function Section({ title, children }) {
  return (
    <div className="bg-white rounded-xl shadow p-6 mb-8">
      <h2 className="text-xl font-semibold mb-4">{title}</h2>
      {children}
    </div>
  );
}
