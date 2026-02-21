import React, { useEffect, useState } from "react";
import { api, setAuth, clearAuth, getToken } from "./api.js";

export default function App() {
  const [mode, setMode] = useState("login"); // login | register
  const [msg, setMsg] = useState("");
  const [err, setErr] = useState("");

  const [authInfo, setAuthInfo] = useState({
    token: getToken(),
    role: localStorage.getItem("role") || "",
    email: localStorage.getItem("email") || ""
  });

  // auth forms
  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [showPassword, setShowPassword] = useState(false);

  // tasks
  const [tasks, setTasks] = useState([]);
  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");

  function resetAlerts() {
    setMsg("");
    setErr("");
  }

  async function loadTasks() {
    resetAlerts();
    try {
      const data = await api.listTasks();
      setTasks(data);
    } catch (e) {
      setErr(e.message);
    }
  }

  useEffect(() => {
    if (authInfo.token) loadTasks();
  }, [authInfo.token]);

  async function handleRegister(e) {
    e.preventDefault();
    resetAlerts();
    try {
      const data = await api.register({ name, email, password, admin: false });
      setAuth(data);
      setAuthInfo({
        token: data.token,
        role: data.role || "",
        email: data.email || ""
      });
      setMsg("Registered & Logged in ✅");
    } catch (e2) {
      setErr(e2.message);
    }
  }

  async function handleLogin(e) {
    e.preventDefault();
    resetAlerts();
    try {
      const data = await api.login({ email, password });
      setAuth(data);
      setAuthInfo({
        token: data.token,
        role: data.role || "",
        email: data.email || ""
      });
      setMsg("Logged in ✅");
    } catch (e2) {
      setErr(e2.message);
    }
  }

  function logout() {
    clearAuth();
    setAuthInfo({ token: null, role: "", email: "" });
    setTasks([]);
    resetAlerts();
    setMsg("Logged out ✅");
  }

  async function addTask(e) {
    e.preventDefault();
    resetAlerts();
    try {
      const created = await api.createTask({ title, description });
      setTasks([created, ...tasks]);
      setTitle("");
      setDescription("");
      setMsg("Task created ✅");
    } catch (e2) {
      setErr(e2.message);
    }
  }

  async function toggleComplete(t) {
    resetAlerts();
    try {
      const updated = await api.updateTask(t.id, { completed: !t.completed });
      setTasks(tasks.map(x => (x.id === t.id ? updated : x)));
      setMsg("Task updated ✅");
    } catch (e2) {
      setErr(e2.message);
    }
  }

  async function removeTask(id) {
    resetAlerts();
    try {
      await api.deleteTask(id);
      setTasks(tasks.filter(x => x.id !== id));
      setMsg("Task deleted ✅");
    } catch (e2) {
      setErr(e2.message);
    }
  }

  const PasswordField = (
    <div style={{ position: "relative" }}>
      <input
        value={password}
        onChange={(e) => setPassword(e.target.value)}
        type={showPassword ? "text" : "password"}
        style={{ paddingRight: "60px" }}
      />
      <button
        type="button"
        onClick={() => setShowPassword(!showPassword)}
        style={{
          position: "absolute",
          right: "10px",
          top: "50%",
          transform: "translateY(-50%)",
          border: "none",
          background: "none",
          cursor: "pointer",
          fontWeight: "bold"
        }}
      >
        {showPassword ? "Hide" : "Show"}
      </button>
    </div>
  );

  if (!authInfo.token) {
    return (
      <div className="container">
        <h1>Task API UI</h1>

        <div className="tabs">
          <button className={mode === "login" ? "active" : ""} onClick={() => setMode("login")}>Login</button>
          <button className={mode === "register" ? "active" : ""} onClick={() => setMode("register")}>Register</button>
        </div>

        {msg && <div className="msg ok">{msg}</div>}
        {err && <div className="msg err">{err}</div>}

        {mode === "register" ? (
          <form onSubmit={handleRegister} className="card">
            <label>Name</label>
            <input value={name} onChange={(e) => setName(e.target.value)} placeholder="Your name" />

            <label>Email</label>
            <input value={email} onChange={(e) => setEmail(e.target.value)} placeholder="Email" />

            <label>Password</label>
            {PasswordField}

            <button type="submit">Register</button>
          </form>
        ) : (
          <form onSubmit={handleLogin} className="card">
            <label>Email</label>
            <input value={email} onChange={(e) => setEmail(e.target.value)} placeholder="Email" />

            <label>Password</label>
            {PasswordField}

            <button type="submit">Login</button>
          </form>
        )}

        <p className="hint">
          Backend: <code>http://localhost:8080</code> • Swagger: <code>/swagger</code>
        </p>
      </div>
    );
  }

  return (
    <div className="container">
      <h1>Dashboard</h1>

      <div className="topbar">
        <div>
          <div><b>User:</b> {authInfo.email}</div>
          <div><b>Role:</b> {authInfo.role}</div>
        </div>
        <button onClick={logout}>Logout</button>
      </div>

      {msg && <div className="msg ok">{msg}</div>}
      {err && <div className="msg err">{err}</div>}

      <form onSubmit={addTask} className="card">
        <h2>Create Task</h2>
        <label>Title</label>
        <input value={title} onChange={(e) => setTitle(e.target.value)} placeholder="Task title" />
        <label>Description</label>
        <textarea value={description} onChange={(e) => setDescription(e.target.value)} placeholder="Task description" />
        <button type="submit">Add</button>
      </form>

      <div className="card">
        <h2>Tasks</h2>
        <button onClick={loadTasks}>Refresh</button>

        {tasks.length === 0 ? (
          <p className="hint">No tasks found.</p>
        ) : (
          <ul className="list">
            {tasks.map((t) => (
              <li key={t.id} className="item">
                <div className="itemMain">
                  <div className={t.completed ? "done" : ""}><b>{t.title}</b></div>
                  <div className="desc">{t.description || "-"}</div>
                  <div className="meta">TaskId: {t.id} • OwnerId: {t.ownerId}</div>
                </div>
                <div className="itemBtns">
                  <button type="button" onClick={() => toggleComplete(t)}>
                    {t.completed ? "Mark Pending" : "Mark Done"}
                  </button>
                  <button type="button" className="danger" onClick={() => removeTask(t.id)}>Delete</button>
                </div>
              </li>
            ))}
          </ul>
        )}
      </div>
    </div>
  );
}