package com.epcr.api.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "workflow_templates")
public class WorkflowTemplate {
    @Id
    private String id;
    private String organizationId;
    private WorkflowType workflowType;
    private String name;
    private List<Map<String, Object>> fields;
    private boolean active;
}
