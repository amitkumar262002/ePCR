import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { api } from "../api";

export default function LoginPage() {
  const [email, setEmail] = useState("admin@epcr.com");
  const [password, setPassword] = useState("Admin@123");
  const [error, setError] = useState("");
  const navigate = useNavigate();

  const submit = async (e) => {
    e.preventDefault();
    setError("");
    try {
      const { data } = await api.post("/auth/login", { email, password });
      localStorage.setItem("token", data.token);
      localStorage.setItem("role", data.role);
      localStorage.setItem("organizationId", data.organizationId);
      localStorage.setItem("userName", data.name);
      navigate("/");
    } catch (err) {
      setError(err.response?.data?.message || "Login failed");
    }
  };

  return (
    <div className="login-wrapper">
      <div className="card login-card">
        <form onSubmit={submit}>
          <h1>ePCR Portal</h1>
          <p className="muted" style={{ marginBottom: '2rem' }}>Secure access to patient care workflows</p>
          
          <div className="form-group">
            <label>Email Address</label>
            <input value={email} onChange={(e) => setEmail(e.target.value)} placeholder="admin@epcr.com" />
          </div>
          
          <div className="form-group">
            <label>Password</label>
            <input type="password" value={password} onChange={(e) => setPassword(e.target.value)} placeholder="••••••••" />
          </div>

          {error && <p className="error" style={{ marginBottom: '1rem' }}>{error}</p>}
          
          <button type="submit" style={{ width: '100%', marginTop: '1rem' }}>Sign In</button>
        </form>
      </div>
    </div>
  );
}
