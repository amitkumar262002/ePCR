package com.epcr.api.service;

import com.epcr.api.model.CareLevel;
import com.epcr.api.model.PatientRecord;
import com.epcr.api.repository.OrganizationRepository;
import com.epcr.api.repository.PatientRecordRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {
    private final PatientRecordRepository patientRecordRepository;
    private final OrganizationRepository organizationRepository;

    public DashboardService(PatientRecordRepository patientRecordRepository, OrganizationRepository organizationRepository) {
        this.patientRecordRepository = patientRecordRepository;
        this.organizationRepository = organizationRepository;
    }

    public Map<String, Object> qaSummary() {
        List<PatientRecord> all = patientRecordRepository.findAll();
        Map<String, Object> out = new HashMap<>();
        out.put("totalRecords", all.size());
        out.put("organizations", organizationRepository.count());
        out.put("primaryCare", patientRecordRepository.countByCareLevel(CareLevel.PRIMARY));
        out.put("emergencyCare", patientRecordRepository.countByCareLevel(CareLevel.EMERGENCY));
        out.put("criticalCare", patientRecordRepository.countByCareLevel(CareLevel.CRITICAL));
        out.put("openCases", all.stream().filter(r -> "OPEN".equalsIgnoreCase(r.getStatus())).count());
        out.put("closedCases", all.stream().filter(r -> "CLOSED".equalsIgnoreCase(r.getStatus())).count());
        return out;
    }
}
