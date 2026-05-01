package com.epcr.api.service;

import com.epcr.api.dto.RecordRequest;
import com.epcr.api.model.PatientRecord;
import com.epcr.api.model.Role;
import com.epcr.api.repository.PatientRecordRepository;
import com.epcr.api.security.AppUserPrincipal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Slf4j
@SuppressWarnings("null")
@Service
public class RecordService {
    private final PatientRecordRepository patientRecordRepository;

    public RecordService(PatientRecordRepository patientRecordRepository) {
        this.patientRecordRepository = patientRecordRepository;
    }

    public PatientRecord create(RecordRequest request, AppUserPrincipal user) {
        log.info("Creating record for patient: {} by user: {}", request.getPatientName(), user.getUserId());
        try {
            PatientRecord record = PatientRecord.builder()
                    .patientName(request.getPatientName())
                    .age(request.getAge())
                    .gender(request.getGender())
                    .careLevel(request.getCareLevel())
                    .workflowType(request.getWorkflowType())
                    .transportId(request.getTransportId())
                    .providerOrganizationId(user.getOrganizationId())
                    .attendingStaffId(user.getUserId())
                    .clinicalData(request.getClinicalData())
                    .status(request.getStatus() == null ? "OPEN" : request.getStatus())
                    .createdAt(Instant.now())
                    .updatedAt(Instant.now())
                    .build();
            PatientRecord saved = patientRecordRepository.save(record);
            log.info("Record saved with ID: {}", saved.getId());
            return saved;
        } catch (Exception e) {
            log.error("Failed to save record", e);
            throw e;
        }
    }

    public List<PatientRecord> listForUser(AppUserPrincipal user) {
        if (user.getRole() == Role.ADMIN || user.getRole() == Role.QUALITY_ASSURANCE) {
            return patientRecordRepository.findAll();
        }
        return patientRecordRepository.findByProviderOrganizationId(user.getOrganizationId());
    }

    public PatientRecord update(String id, RecordRequest request, AppUserPrincipal user) {
        log.info("Updating record ID: {} by user: {}", id, user.getUserId());
        PatientRecord existing = patientRecordRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Record not found with ID: " + id));

        if (!existing.getProviderOrganizationId().equals(user.getOrganizationId()) && user.getRole() != Role.ADMIN) {
            log.warn("Access denied for user {} to update record {}", user.getUserId(), id);
            throw new AccessDeniedException("Cannot edit other organization records");
        }

        existing.setPatientName(request.getPatientName());
        existing.setAge(request.getAge());
        existing.setGender(request.getGender());
        existing.setCareLevel(request.getCareLevel());
        existing.setWorkflowType(request.getWorkflowType());
        existing.setTransportId(request.getTransportId());
        existing.setClinicalData(request.getClinicalData());
        existing.setStatus(request.getStatus() == null ? existing.getStatus() : request.getStatus());
        existing.setUpdatedAt(Instant.now());

        PatientRecord saved = patientRecordRepository.save(existing);
        log.info("Record updated successfully in MongoDB. ID: {}", saved.getId());
        return saved;
    }

    public void delete(String id, AppUserPrincipal user) {
        PatientRecord existing = patientRecordRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Record not found"));
        if (!existing.getProviderOrganizationId().equals(user.getOrganizationId()) && user.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Cannot delete other organization records");
        }
        patientRecordRepository.deleteById(id);
    }
}
