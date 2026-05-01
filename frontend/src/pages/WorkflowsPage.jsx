import { useEffect, useState } from "react";
import { api } from "../api";

export default function WorkflowsPage() {
  const [items, setItems] = useState([]);
  const [form, setForm] = useState({
    organizationId: localStorage.getItem("organizationId"),
    workflowType: "INCIDENT_REPORT",
    name: "",
    fields: [],
    active: true
  });
  const [fieldDraft, setFieldDraft] = useState({ key: "", label: "", type: "text", required: true });

  const load = async () => {
    const { data } = await api.get("/workflows");
    setItems(data);
  };

  useEffect(() => {
    load();
  }, []);

  const addField = () => {
    if (!fieldDraft.key || !fieldDraft.label) return;
    setForm({ ...form, fields: [...form.fields, fieldDraft] });
    setFieldDraft({ key: "", label: "", type: "text", required: true });
  };

  const save = async (e) => {
    e.preventDefault();
    await api.post("/workflows", form);
    setForm({ ...form, name: "", fields: [] });
    load();
  };

  return (
    <section>
      <h1>Workflow Configuration Admin</h1>
      <div className="grid two">
        <form className="card" onSubmit={save}>
          <h3>Create/Deploy Workflow</h3>
          <input placeholder="Template Name" value={form.name} onChange={(e) => setForm({ ...form, name: e.target.value })} required />
          <select value={form.workflowType} onChange={(e) => setForm({ ...form, workflowType: e.target.value })}>
            <option>INCIDENT_REPORT</option>
            <option>SAFETY_REPORT</option>
            <option>CLINICAL_SERVICES</option>
            <option>MEDICATIONS</option>
            <option>COLLISION_REPORT</option>
          </select>
          <div className="inline">
            <input placeholder="field key" value={fieldDraft.key} onChange={(e) => setFieldDraft({ ...fieldDraft, key: e.target.value })} />
            <input placeholder="field label" value={fieldDraft.label} onChange={(e) => setFieldDraft({ ...fieldDraft, label: e.target.value })} />
            <select value={fieldDraft.type} onChange={(e) => setFieldDraft({ ...fieldDraft, type: e.target.value })}>
              <option>text</option>
              <option>textarea</option>
              <option>select</option>
            </select>
            <button type="button" onClick={addField}>Add Field</button>
          </div>
          <pre>{JSON.stringify(form.fields, null, 2)}</pre>
          <button type="submit">Save Workflow</button>
        </form>

        <div className="card">
          <h3>Current Templates</h3>
          {items.map((it) => (
            <div key={it.id} className="list-item">
              <div>
                <strong>{it.name}</strong>
                <p className="muted">{it.workflowType} | fields: {it.fields?.length || 0}</p>
              </div>
            </div>
          ))}
        </div>
      </div>
    </section>
  );
}
