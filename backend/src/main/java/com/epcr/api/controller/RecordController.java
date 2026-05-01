package com.epcr.api.controller;

import com.epcr.api.dto.RecordRequest;
import com.epcr.api.model.PatientRecord;
import com.epcr.api.security.AppUserPrincipal;
import com.epcr.api.service.RecordService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/records")
public class RecordController {
    private final RecordService recordService;

    public RecordController(RecordService recordService) {
        this.recordService = recordService;
    }

    @GetMapping
    public ResponseEntity<List<PatientRecord>> list(@AuthenticationPrincipal AppUserPrincipal principal) {
        return ResponseEntity.ok(recordService.listForUser(principal));
    }

    @PostMapping
    public ResponseEntity<PatientRecord> create(@Valid @RequestBody RecordRequest request,
                                                @AuthenticationPrincipal AppUserPrincipal principal) {
        return ResponseEntity.ok(recordService.create(request, principal));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientRecord> update(@PathVariable String id,
                                                @Valid @RequestBody RecordRequest request,
                                                @AuthenticationPrincipal AppUserPrincipal principal) {
        return ResponseEntity.ok(recordService.update(id, request, principal));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id,
                                       @AuthenticationPrincipal AppUserPrincipal principal) {
        recordService.delete(id, principal);
        return ResponseEntity.noContent().build();
    }
}
