import React from "react";

const DashboardPage: React.FC = () => {
  return (
    <div className="container">
      <h2>Dashboard</h2>
      <p>Welcome to the College Management System dashboard.</p>
      <ul>
        <li>View and search student marks.</li>
        <li>View course details.</li>
        <li>View and manage fee details.</li>
      </ul>
    </div>
  );
};

export default DashboardPage;
