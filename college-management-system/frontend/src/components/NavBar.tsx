import React from "react";
import { Link, useNavigate } from "react-router-dom";

const NavBar: React.FC = () => {
  const navigate = useNavigate();
  const token = localStorage.getItem("token");

  const logout = () => {
    localStorage.removeItem("token");
    navigate("/login");
  };

  return (
    <nav className="navbar">
      <span className="navbar-brand">College Management</span>
      {token && (
        <ul className="nav-links">
          <li><Link to="/">Dashboard</Link></li>
          <li><Link to="/students/marks">Student Marks</Link></li>
          <li><Link to="/courses">Courses</Link></li>
          <li><Link to="/fees">Fees</Link></li>
          <li><button onClick={logout}>Logout</button></li>
        </ul>
      )}
      {!token && (
        <ul className="nav-links">
          <li><Link to="/login">Login</Link></li>
          <li><Link to="/register">Register</Link></li>
        </ul>
      )}
    </nav>
  );
};

export default NavBar;
