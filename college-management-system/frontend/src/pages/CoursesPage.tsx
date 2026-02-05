import React, { useEffect, useState } from "react";
import api from "../api/client";

interface Course {
  id: number;
  code: string;
  name: string;
  credits: number;
}

const CoursesPage: React.FC = () => {
  const [courses, setCourses] = useState<Course[]>([]);
  const [error, setError] = useState("");

  useEffect(() => {
    const load = async () => {
      try {
        const res = await api.get("/courses");
        setCourses(res.data);
      } catch (err: any) {
        setError("Unable to load courses.");
      }
    };
    load();
  }, []);

  return (
    <div className="container">
      <h2>Course Details</h2>
      {error && <p className="error">{error}</p>}
      <table>
        <thead>
          <tr>
            <th>Code</th>
            <th>Name</th>
            <th>Credits</th>
          </tr>
        </thead>
        <tbody>
          {courses.map(c => (
            <tr key={c.id}>
              <td>{c.code}</td>
              <td>{c.name}</td>
              <td>{c.credits}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
};

export default CoursesPage;
