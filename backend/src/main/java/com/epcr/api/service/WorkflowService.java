package com.epcr.api.service;

import com.epcr.api.model.WorkflowTemplate;
import com.epcr.api.model.Role;
import com.epcr.api.repository.WorkflowTemplateRepository;
import com.epcr.api.security.AppUserPrincipal;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkflowService {
    private final WorkflowTemplateRepository workflowTemplateRepository;

    public WorkflowService(WorkflowTemplateRepository workflowTemplateRepository) {
        this.workflowTemplateRepository = workflowTemplateRepository;
    }

    public List<WorkflowTemplate> getForOrganization(String organizationId) {
        return workflowTemplateRepository.findByOrganizationId(organizationId);
    }

    public WorkflowTemplate save(WorkflowTemplate workflowTemplate, AppUserPrincipal user) {
        if (workflowTemplate.getOrganizationId() == null) {
            workflowTemplate.setOrganizationId(user.getOrganizationId());
        }
        if (!workflowTemplate.getOrganizationId().equals(user.getOrganizationId()) && user.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Cannot configure another organization");
        }
        return workflowTemplateRepository.save(workflowTemplate);
    }
}
