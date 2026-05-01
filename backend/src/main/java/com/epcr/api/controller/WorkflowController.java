package com.epcr.api.controller;

import com.epcr.api.model.WorkflowTemplate;
import com.epcr.api.security.AppUserPrincipal;
import com.epcr.api.service.WorkflowService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/workflows")
public class WorkflowController {
    private final WorkflowService workflowService;

    public WorkflowController(WorkflowService workflowService) {
        this.workflowService = workflowService;
    }

    @GetMapping
    public ResponseEntity<List<WorkflowTemplate>> getOwn(Authentication authentication) {
        AppUserPrincipal principal = (AppUserPrincipal) authentication.getPrincipal();
        return ResponseEntity.ok(workflowService.getForOrganization(principal.getOrganizationId()));
    }

    @PostMapping
    public ResponseEntity<WorkflowTemplate> upsert(@RequestBody WorkflowTemplate workflowTemplate,
                                                   @AuthenticationPrincipal AppUserPrincipal principal) {
        return ResponseEntity.ok(workflowService.save(workflowTemplate, principal));
    }
}
