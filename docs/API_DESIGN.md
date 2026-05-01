# API Design

Base URL: `/api`

## Auth
- `POST /auth/login`
  - Request: `{ "email": "...", "password": "..." }`
  - Response: `{ token, userId, name, email, role, organizationId }`

## Workflow Templates (Admin/Org Config)
- `GET /workflows`
  - Returns templates for current user's organization.
- `POST /workflows`
  - Upsert workflow template.
  - Request:
```json
{
  "organizationId": "optional-for-admin",
  "workflowType": "INCIDENT_REPORT",
  "name": "Incident Base Form",
  "fields": [
    { "key": "incidentType", "label": "Incident Type", "type": "text", "required": true }
  ],
  "active": true
}
```

## Patient Records
- `GET /records`
  - Admin/QA: all records
  - Others: only own organization records
- `POST /records`
  - Create new patient record for current user organization
- `PUT /records/{id}`
  - Update record (org-scoped except admin)
- `DELETE /records/{id}`
  - Delete record (org-scoped except admin)

Record request payload:
```json
{
  "patientName": "John Carter",
  "age": 64,
  "gender": "Male",
  "careLevel": "EMERGENCY",
  "workflowType": "CLINICAL_SERVICES",
  "transportId": "TR-1001",
  "status": "OPEN",
  "clinicalData": {
    "chiefComplaint": "Chest pain",
    "vitals": "BP 150/90"
  }
}
```

## QA Dashboard
- `GET /dashboard/qa`
  - Roles: `ADMIN`, `QUALITY_ASSURANCE`
  - Returns aggregate operational + clinical metrics.
