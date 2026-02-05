import React, { useState } from "react";
import api from "../api/client";

interface Student {
  id: number;
  rollNumber: string;
  name: string;
  internalMarks: number;
  externalMarks: number;
  courseId: number;
}

const StudentMarksPage: React.FC = () => {
  const [rollNumber, setRollNumber] = useState("");
  const [student, setStudent] = useState<Student | null>(null);
  const [error, setError] = useState("");

  const search = async (e: React.FormEvent) => {
    e.preventDefault();
    setError("");
    setStudent(null);
    try {
      const res = await api.get(`/students/roll/${rollNumber}`);
      setStudent(res.data);
    } catch (err: any) {
      setError("Student not found.");
    }
  };

  return (
    <div className="container">
      <h2>Student Marks Details</h2>
      <form onSubmit={search}>
        <label>Roll Number</label>
        <input
          value={rollNumber}
          onChange={e => setRollNumber(e.target.value)}
          required
        />
        <button type="submit">Search</button>
      </form>
      {error && <p className="error">{error}</p>}
      {student && (
        <div className="card">
          <h3>{student.name}</h3>
          <p>Roll: {student.rollNumber}</p>
          <p>Internal Marks: {student.internalMarks}</p>
          <p>External Marks: {student.externalMarks}</p>
        </div>
      )}
    </div>
  );
};

export default StudentMarksPage;
