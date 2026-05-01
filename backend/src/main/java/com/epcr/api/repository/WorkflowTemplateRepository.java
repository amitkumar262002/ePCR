package com.epcr.api.repository;

import com.epcr.api.model.WorkflowTemplate;
import com.epcr.api.model.WorkflowType;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface WorkflowTemplateRepository extends MongoRepository<WorkflowTemplate, String> {
    List<WorkflowTemplate> findByOrganizationId(String organizationId);
    List<WorkflowTemplate> findByOrganizationIdAndWorkflowType(String organizationId, WorkflowType workflowType);
}
