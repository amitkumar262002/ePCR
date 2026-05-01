package com.epcr.api.repository;

import com.epcr.api.model.CareLevel;
import com.epcr.api.model.PatientRecord;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PatientRecordRepository extends MongoRepository<PatientRecord, String> {
    List<PatientRecord> findByProviderOrganizationId(String organizationId);
    long countByCareLevel(CareLevel careLevel);
}
