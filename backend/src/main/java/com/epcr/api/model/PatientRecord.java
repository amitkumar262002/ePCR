package com.epcr.api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "patient_records")
public class PatientRecord {
    @Id
    private String id;
    private String patientName;
    private Integer age;
    private String gender;
    private CareLevel careLevel;
    private WorkflowType workflowType;
    private String transportId;
    private String providerOrganizationId;
    private String attendingStaffId;
    private Map<String, Object> clinicalData;
    private String status;
    private Instant createdAt;
    private Instant updatedAt;
}
