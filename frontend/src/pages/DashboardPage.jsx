import { useEffect, useState } from "react";
import { api } from "../api";

export default function DashboardPage() {
  const [qa, setQa] = useState(null);
  const role = localStorage.getItem("role");

  useEffect(() => {
    if (role === "ADMIN" || role === "QUALITY_ASSURANCE") {
      api.get("/dashboard/qa").then((res) => setQa(res.data)).catch(() => setQa(null));
    }
  }, [role]);

  return (
    <section>
      <h1>Operational Dashboard</h1>
      <p className="muted" style={{ marginBottom: '2rem' }}>Centralized patient care operations and transport documentation monitoring.</p>
      
      {qa ? (
        <div className="grid">
          <div className="card stat">
            <h3>Total Patient Records</h3>
            <p>{qa.totalRecords || 0}</p>
          </div>
          <div className="card stat">
            <h3>Contracted Providers</h3>
            <p>{qa.organizations || 0}</p>
          </div>
          <div className="card stat">
            <h3>Active Workflows</h3>
            <p>{qa.workflowTemplates || 0}</p>
          </div>
          <div className="card">
            <h3>Quick Actions</h3>
            <div className="grid" style={{ gridTemplateColumns: '1fr 1fr', gap: '0.5rem' }}>
              <button onClick={() => window.location.href='/records'}>New Record</button>
              <button className="danger" onClick={() => window.location.href='/workflows'}>Config Forms</button>
            </div>
          </div>
        </div>
      ) : (
        <div className="card">
          <h3>Welcome, {role}</h3>
          <p className="muted">Use the sidebar to navigate through patient records and operational workflows.</p>
          {role === 'ADMIN' && <p className="error" style={{ marginTop: '1rem' }}>Admin access detected. Loading system-wide metrics...</p>}
        </div>
      )}
    </section>
  );
}
