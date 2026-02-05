import React, { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import api from "../api/client";

const RegisterPage: React.FC = () => {
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [confirm, setConfirm] = useState("");
  const [error, setError] = useState("");
  const [msg, setMsg] = useState("");
  const navigate = useNavigate();

  const handleSubmit = async (e: React.FormEvent) => {
    e.preventDefault();
    setError("");
    setMsg("");
    if (password !== confirm) {
      setError("Passwords do not match.");
      return;
    }
    try {
      await api.post("/auth/register", { email, password });
      setMsg("Registered successfully. Please login.");
      setTimeout(() => navigate("/login"), 1500);
    } catch (err: any) {
      setError(
        err.response?.data?.message ||
          "User is already registered. Please login to the application."
      );
    }
  };

  return (
    <div className="container">
      <h2>Register</h2>
      {error && <p className="error">{error}</p>}
      {msg && <p className="success">{msg}</p>}
      <form onSubmit={handleSubmit}>
        <label>Email</label>
        <input
          type="email"
          value={email}
          required
          onChange={e => setEmail(e.target.value)}
        />
        <label>Password</label>
        <input
          type="password"
          value={password}
          required
          onChange={e => setPassword(e.target.value)}
        />
        <label>Confirm Password</label>
        <input
          type="password"
          value={confirm}
          required
          onChange={e => setConfirm(e.target.value)}
        />
        <button type="submit">Register</button>
      </form>
      <p>
        Already registered? <Link to="/login">Login</Link>
      </p>
    </div>
  );
};

export default RegisterPage;
