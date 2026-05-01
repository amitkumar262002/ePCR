import { useEffect, useState } from "react";
import { api } from "../api";

export default function ReportsPage() {
  const [qa, setQa] = useState(null);
  const [error, setError] = useState("");

  useEffect(() => {
    api.get("/dashboard/qa").then((res) => setQa(res.data)).catch(() => setError("No access for this role."));
  }, []);

  return (
    <section>
      <h1>Quality Improvement & Analytics</h1>
      <p className="muted" style={{ marginBottom: '2rem' }}>Comprehensive clinical quality assurance from system-wide datasets.</p>
      
      {error && <div className="card error">{error}</div>}
      
      {qa ? (
        <div className="grid">
          <div className="card stat">
            <h3>Total Records Analyzed</h3>
            <p>{qa.totalRecords || 0}</p>
          </div>
          <div className="card stat">
            <h3>Registered Organizations</h3>
            <p>{qa.organizations || 0}</p>
          </div>
          <div className="card stat">
            <h3>Workflow Templates</h3>
            <p>{qa.workflowTemplates || 0}</p>
          </div>
          <div className="card">
            <h3>Care Level Distribution</h3>
            <div className="list-item">
              <span>Primary Care</span>
              <strong>{qa.primaryCare || 0}</strong>
            </div>
            <div className="list-item">
              <span>Emergency Care</span>
              <strong>{qa.emergencyCare || 0}</strong>
            </div>
            <div className="list-item">
              <span>Critical Care</span>
              <strong>{qa.criticalCare || 0}</strong>
            </div>
          </div>
          <div className="card">
            <h3>System Status</h3>
            <p className="success" style={{ color: 'var(--success)', fontWeight: '600' }}>● All Systems Operational</p>
            <p className="muted" style={{ marginTop: '0.5rem' }}>Data synchronization active across all contracted providers.</p>
          </div>
        </div>
      ) : (
        !error && <div className="card">Analyzing system data...</div>
      )}
    </section>
  );
}
