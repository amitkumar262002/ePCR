package com.epcr.api.dto;

import com.epcr.api.model.CareLevel;
import com.epcr.api.model.WorkflowType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Map;

@Data
public class RecordRequest {
    @NotBlank
    private String patientName;
    @NotNull
    private Integer age;
    @NotBlank
    private String gender;
    @NotNull
    private CareLevel careLevel;
    @NotNull
    private WorkflowType workflowType;
    @NotBlank
    private String transportId;
    @NotNull
    private Map<String, Object> clinicalData;
    private String status;
}
