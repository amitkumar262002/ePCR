package com.epcr.api.config;

import com.epcr.api.model.*;
import com.epcr.api.repository.OrganizationRepository;
import com.epcr.api.repository.PatientRecordRepository;
import com.epcr.api.repository.UserRepository;
import com.epcr.api.repository.WorkflowTemplateRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Configuration
@SuppressWarnings("null")
public class SeedDataConfig {

    @Bean
    CommandLineRunner seedData(OrganizationRepository organizationRepository,
                               UserRepository userRepository,
                               WorkflowTemplateRepository workflowTemplateRepository,
                               PatientRecordRepository patientRecordRepository,
                               PasswordEncoder passwordEncoder) {
        return args -> {
            Organization orgA;
            Organization orgB;

            if (organizationRepository.count() == 0) {
                orgA = organizationRepository.save(Organization.builder().name("Metro EMS").code("METRO").build());
                orgB = organizationRepository.save(Organization.builder().name("CityCare Transport").code("CITYCARE").build());
            } else {
                List<Organization> orgs = organizationRepository.findAll();
                orgA = orgs.get(0);
                orgB = orgs.size() > 1 ? orgs.get(1) : orgA;
            }

            if (orgA == null || orgB == null) return; // Safety check

            if (userRepository.count() == 0) {
                userRepository.saveAll(List.of(
                        User.builder().name("Platform Admin").email("admin@epcr.com").password(passwordEncoder.encode("Admin@123")).role(Role.ADMIN).organizationId(orgA.getId()).build(),
                        User.builder().name("Dr. Alice").email("doctor@metro.com").password(passwordEncoder.encode("Doctor@123")).role(Role.DOCTOR).organizationId(orgA.getId()).build(),
                        User.builder().name("Nurse Bob").email("nurse@metro.com").password(passwordEncoder.encode("Nurse@123")).role(Role.NURSE).organizationId(orgA.getId()).build(),
                        User.builder().name("QA Lead").email("qa@epcr.com").password(passwordEncoder.encode("Qa@123456")).role(Role.QUALITY_ASSURANCE).organizationId(orgA.getId()).build(),
                        User.builder().name("Provider User").email("provider@citycare.com").password(passwordEncoder.encode("Provider@123")).role(Role.SERVICE_PROVIDER).organizationId(orgB.getId()).build()
                ));
            }

            if (workflowTemplateRepository.count() == 0) {
                workflowTemplateRepository.saveAll(List.of(
                        WorkflowTemplate.builder().organizationId(orgA.getId()).workflowType(WorkflowType.INCIDENT_REPORT).name("Incident Base Form").active(true)
                                .fields(List.of(
                                        Map.of("key", "incidentType", "label", "Incident Type", "type", "text", "required", true),
                                        Map.of("key", "severity", "label", "Severity", "type", "select", "options", List.of("Low", "Medium", "High"), "required", true)
                                )).build(),
                        WorkflowTemplate.builder().organizationId(orgA.getId()).workflowType(WorkflowType.CLINICAL_SERVICES).name("Clinical Services Form").active(true)
                                .fields(List.of(
                                        Map.of("key", "chiefComplaint", "label", "Chief Complaint", "type", "text", "required", true),
                                        Map.of("key", "vitals", "label", "Vitals Summary", "type", "textarea", "required", true)
                                )).build(),
                        WorkflowTemplate.builder().organizationId(orgB.getId()).workflowType(WorkflowType.SAFETY_REPORT).name("Safety Assessment Form").active(true)
                                .fields(List.of(
                                        Map.of("key", "hazardIdentified", "label", "Hazard Identified", "type", "text", "required", true),
                                        Map.of("key", "riskControl", "label", "Risk Control", "type", "textarea", "required", false)
                                )).build()
                ));
            }

            if (patientRecordRepository.count() == 0) {
                patientRecordRepository.saveAll(List.of(
                        PatientRecord.builder().patientName("John Carter").age(64).gender("Male").careLevel(CareLevel.EMERGENCY)
                                .workflowType(WorkflowType.CLINICAL_SERVICES).transportId("TR-1001").providerOrganizationId(orgA.getId())
                                .attendingStaffId("seed-user").clinicalData(Map.of("chiefComplaint", "Chest pain", "vitals", "BP 150/90"))
                                .status("OPEN").createdAt(Instant.now()).updatedAt(Instant.now()).build(),
                        PatientRecord.builder().patientName("Martha Jones").age(42).gender("Female").careLevel(CareLevel.PRIMARY)
                                .workflowType(WorkflowType.SAFETY_REPORT).transportId("TR-1002").providerOrganizationId(orgB.getId())
                                .attendingStaffId("seed-user").clinicalData(Map.of("hazardIdentified", "Wet floor", "riskControl", "Marked area"))
                                .status("CLOSED").createdAt(Instant.now()).updatedAt(Instant.now()).build()
                ));
            }
        };
    }
}
