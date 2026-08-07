import { useLocation, useNavigate } from "react-router-dom";

export default function Dashboard() {
  const navigate = useNavigate();
  const location = useLocation();
  const username = location.state?.username;

  const handleLogout = () => {
    navigate("/login", { replace: true });
  };

  return (
    <div className="min-vh-100 bg-light">
      <nav className="navbar navbar-dark bg-primary">
        <div className="container">
          <span className="navbar-brand mb-0 h1">Employee Management System</span>
          <button className="btn btn-outline-light btn-sm" onClick={handleLogout}>
            Logout
          </button>
        </div>
      </nav>

      <div className="container py-5">
        <div className="card shadow-sm border-0">
          <div className="card-body">
            <h4 className="card-title">Dashboard</h4>
            <p className="card-text text-muted mb-0">
              Welcome{username ? `, ${username}` : ""}! You have successfully logged in.
            </p>
          </div>
        </div>
      </div>
    </div>
  );
}
