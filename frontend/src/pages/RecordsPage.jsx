import { useEffect, useMemo, useState } from "react";
import { api } from "../api";

const blankForm = {
  patientName: "",
  age: 0,
  gender: "",
  careLevel: "PRIMARY",
  workflowType: "INCIDENT_REPORT",
  transportId: "",
  status: "OPEN",
  clinicalData: {}
};

export default function RecordsPage() {
  const [records, setRecords] = useState([]);
  const [form, setForm] = useState(blankForm);
  const [selectedId, setSelectedId] = useState(null);
  const [fieldInput, setFieldInput] = useState({ key: "", value: "" });
  const [loading, setLoading] = useState(false);

  const load = async () => {
    try {
      const { data } = await api.get("/records");
      setRecords(data);
    } catch (err) {
      console.error("Failed to load records", err);
    }
  };

  useEffect(() => {
    load();
  }, []);

  const isEdit = useMemo(() => Boolean(selectedId), [selectedId]);

  const save = async (e) => {
    e.preventDefault();
    if (loading) return;
    setLoading(true);
    try {
      if (isEdit) {
        await api.put(`/records/${selectedId}`, form);
      } else {
        await api.post("/records", form);
      }
      // Success logic: clear form first
      setForm(blankForm);
      setSelectedId(null);
      setFieldInput({ key: "", value: "" });
      await load();
      alert("Record saved successfully!");
    } catch (err) {
      console.error("Save error", err);
      alert("Error saving record: " + (err.response?.data?.message || err.message));
    } finally {
      setLoading(false);
    }
  };

  const edit = (record) => {
    setSelectedId(record.id);
    setForm({ ...record, clinicalData: record.clinicalData || {} });
  };

  const remove = async (id) => {
    if (!window.confirm("Are you sure?")) return;
    try {
      await api.delete(`/records/${id}`);
      await load();
    } catch (err) {
      alert("Error deleting record");
    }
  };

  const addField = () => {
    if (!fieldInput.key) return;
    setForm({
      ...form,
      clinicalData: {
        ...form.clinicalData,
        [fieldInput.key]: fieldInput.value
      }
    });
    setFieldInput({ key: "", value: "" });
  };

  return (
    <section>
      <h1>Patient Record Management</h1>
      <div className="grid two">
        <form className="card" onSubmit={save}>
          <h3>{isEdit ? "Update" : "New"} ePCR Record</h3>
          <input placeholder="Patient Name" value={form.patientName} onChange={(e) => setForm({ ...form, patientName: e.target.value })} required />
          <input type="number" placeholder="Age" value={form.age} onChange={(e) => setForm({ ...form, age: Number(e.target.value) })} required />
          <select value={form.gender} onChange={(e) => setForm({ ...form, gender: e.target.value })} required>
            <option value="">Select Gender</option>
            <option>Male</option>
            <option>Female</option>
            <option>Others</option>
          </select>
          <select value={form.careLevel} onChange={(e) => setForm({ ...form, careLevel: e.target.value })}>
            <option>PRIMARY</option>
            <option>EMERGENCY</option>
            <option>CRITICAL</option>
          </select>
          <select value={form.workflowType} onChange={(e) => setForm({ ...form, workflowType: e.target.value })}>
            <option>INCIDENT_REPORT</option>
            <option>SAFETY_REPORT</option>
            <option>CLINICAL_SERVICES</option>
            <option>MEDICATIONS</option>
            <option>COLLISION_REPORT</option>
          </select>
          <input placeholder="Transport ID" value={form.transportId} onChange={(e) => setForm({ ...form, transportId: e.target.value })} required />
          <select value={form.status} onChange={(e) => setForm({ ...form, status: e.target.value })}>
            <option>OPEN</option>
            <option>CLOSED</option>
          </select>
          <div className="inline">
            <input placeholder="Clinical key" value={fieldInput.key} onChange={(e) => setFieldInput({ ...fieldInput, key: e.target.value })} />
            <input placeholder="Clinical value" value={fieldInput.value} onChange={(e) => setFieldInput({ ...fieldInput, value: e.target.value })} />
            <button type="button" onClick={addField}>Add</button>
          </div>
          <pre>{JSON.stringify(form.clinicalData, null, 2)}</pre>
          <button type="submit" disabled={loading}>
            {loading ? "Saving..." : (isEdit ? "Update" : "Create")}
          </button>
        </form>

        <div className="card">
          <h3>Records</h3>
          {records.map((r) => (
            <div key={r.id} className="list-item">
              <div>
                <strong>{r.patientName}</strong> ({r.careLevel}) - {r.transportId}
              </div>
              <div className="inline">
                <button type="button" onClick={() => edit(r)}>Edit</button>
                <button type="button" className="danger" onClick={() => remove(r.id)}>Delete</button>
              </div>
            </div>
          ))}
        </div>
      </div>
    </section>
  );
}
