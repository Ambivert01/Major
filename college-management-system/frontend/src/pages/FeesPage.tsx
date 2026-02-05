import React, { useState } from "react";
import api from "../api/client";

interface Fee {
  id: number;
  studentId: number;
  totalFee: number;
  paidAmount: number;
  balanceAmount: number;
}

const FeesPage: React.FC = () => {
  const [studentId, setStudentId] = useState("");
  const [fee, setFee] = useState<Fee | null>(null);
  const [error, setError] = useState("");

  const search = async (e: React.FormEvent) => {
    e.preventDefault();
    setError("");
    setFee(null);
    try {
      const res = await api.get(`/fees/student/${studentId}`);
      setFee(res.data);
    } catch (err: any) {
      setError("Fee details not found.");
    }
  };

  return (
    <div className="container">
      <h2>Fees Details</h2>
      <form onSubmit={search}>
        <label>Student ID</label>
        <input
          value={studentId}
          onChange={e => setStudentId(e.target.value)}
          required
        />
        <button type="submit">Search</button>
      </form>
      {error && <p className="error">{error}</p>}
      {fee && (
        <div className="card">
          <p>Total Fee: {fee.totalFee}</p>
          <p>Paid: {fee.paidAmount}</p>
          <p>Balance: {fee.balanceAmount}</p>
        </div>
      )}
    </div>
  );
};

export default FeesPage;
