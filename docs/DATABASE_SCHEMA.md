# MongoDB Schema

## organizations
```json
{
  "_id": "ObjectId",
  "name": "Metro EMS",
  "code": "METRO"
}
```

## users
```json
{
  "_id": "ObjectId",
  "name": "Platform Admin",
  "email": "admin@epcr.com",
  "password": "<bcrypt-hash>",
  "role": "ADMIN",
  "organizationId": "ObjectId"
}
```

## workflow_templates
```json
{
  "_id": "ObjectId",
  "organizationId": "ObjectId",
  "workflowType": "INCIDENT_REPORT",
  "name": "Incident Base Form",
  "fields": [
    { "key": "incidentType", "label": "Incident Type", "type": "text", "required": true }
  ],
  "active": true
}
```

## patient_records
```json
{
  "_id": "ObjectId",
  "patientName": "John Carter",
  "age": 64,
  "gender": "Male",
  "careLevel": "EMERGENCY",
  "workflowType": "CLINICAL_SERVICES",
  "transportId": "TR-1001",
  "providerOrganizationId": "ObjectId",
  "attendingStaffId": "ObjectId-or-seed",
  "clinicalData": {
    "chiefComplaint": "Chest pain"
  },
  "status": "OPEN",
  "createdAt": "ISODate",
  "updatedAt": "ISODate"
}
```

## Suggested Indexes
- `users.email` unique
- `patient_records.providerOrganizationId`
- `patient_records.workflowType`
- `patient_records.careLevel`
- `workflow_templates.organizationId`
