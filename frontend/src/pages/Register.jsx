import { useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../api.js";

const initialForm = {
  fullName: "",
  email: "",
  mobileNumber: "",
  username: "",
  password: "",
  department: "",
  designation: "",
};

export default function Register() {
  const navigate = useNavigate();
  const [form, setForm] = useState(initialForm);
  const [errors, setErrors] = useState({});
  const [apiError, setApiError] = useState("");
  const [success, setSuccess] = useState("");
  const [loading, setLoading] = useState(false);

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const validate = () => {
    const next = {};
    if (!form.fullName.trim()) next.fullName = "Full name is required.";
    if (!form.email.trim()) {
      next.email = "Email is required.";
    } else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(form.email)) {
      next.email = "Enter a valid email address.";
    }
    if (!form.mobileNumber.trim()) {
      next.mobileNumber = "Mobile number is required.";
    } else if (!/^\d{10}$/.test(form.mobileNumber)) {
      next.mobileNumber = "Enter a valid 10-digit mobile number.";
    }
    if (!form.username.trim()) next.username = "Username is required.";
    if (!form.password.trim()) {
      next.password = "Password is required.";
    } else if (form.password.length < 6) {
      next.password = "Password must be at least 6 characters.";
    }
    if (!form.department.trim()) next.department = "Department is required.";
    if (!form.designation.trim()) next.designation = "Designation is required.";
    return next;
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setApiError("");
    setSuccess("");

    const found = validate();
    setErrors(found);
    if (Object.keys(found).length > 0) return;

    setLoading(true);
    try {
      const { data } = await api.post("/api/auth/register", form);
      if (data.status) {
        setSuccess(data.message || "Registration Successful");
        setForm(initialForm);
      } else {
        setApiError(data.message || "Registration failed");
      }
    } catch (err) {
      setApiError("Unable to reach the server. Please try again.");
    } finally {
      setLoading(false);
    }
  };

  const field = (name, label, type = "text", placeholder = "") => (
    <div className="mb-3">
      <label htmlFor={name} className="form-label">
        {label}
      </label>
      <input
        id={name}
        name={name}
        type={type}
        className={`form-control ${errors[name] ? "is-invalid" : ""}`}
        placeholder={placeholder}
        value={form[name]}
        onChange={handleChange}
      />
      {errors[name] && <div className="invalid-feedback">{errors[name]}</div>}
    </div>
  );

  return (
    <div className="min-vh-100 d-flex align-items-center justify-content-center bg-light py-4">
      <div className="card shadow-sm border-0" style={{ width: "100%", maxWidth: "520px" }}>
        <div className="card-body p-4">
          <h4 className="card-title text-center mb-1">Employee Registration</h4>
          <p className="text-center text-muted mb-4">Create your employee account</p>

          {apiError && (
            <div className="alert alert-danger py-2" role="alert">
              {apiError}
            </div>
          )}

          {success ? (
            <div className="text-center">
              <div className="alert alert-success py-2" role="alert">
                {success}
              </div>
              <button className="btn btn-primary w-100" onClick={() => navigate("/login")}>
                Go to Login
              </button>
            </div>
          ) : (
            <form onSubmit={handleSubmit} noValidate>
              <div className="row">
                <div className="col-md-6">{field("fullName", "Full Name", "text", "Enter full name")}</div>
                <div className="col-md-6">{field("email", "Email", "email", "name@example.com")}</div>
              </div>
              <div className="row">
                <div className="col-md-6">{field("mobileNumber", "Mobile Number", "text", "10-digit number")}</div>
                <div className="col-md-6">{field("username", "Username", "text", "Choose a username")}</div>
              </div>
              <div className="row">
                <div className="col-md-6">{field("password", "Password", "password", "Min 6 characters")}</div>
                <div className="col-md-6">{field("department", "Department", "text", "e.g. Engineering")}</div>
              </div>
              {field("designation", "Designation", "text", "e.g. Software Engineer")}

              <button type="submit" className="btn btn-primary w-100" disabled={loading}>
                {loading ? "Registering..." : "Register"}
              </button>

              <p className="text-center mt-3 mb-0">
                Already have an account?{" "}
                <button type="button" className="btn btn-link p-0 align-baseline" onClick={() => navigate("/login")}>
                  Login
                </button>
              </p>
            </form>
          )}
        </div>
      </div>
    </div>
  );
}
