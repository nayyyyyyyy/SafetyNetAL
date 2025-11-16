package com.safetynet.alerts.service;

import com.safetynet.alerts.model.MedicalRecord;
import com.safetynet.alerts.repository.MedicalRecordRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class MedicalRecordService {

    private static final Logger logger = LoggerFactory.getLogger(MedicalRecordService.class);

    private final MedicalRecordRepository repository;

    public MedicalRecordService(MedicalRecordRepository repository) {
        this.repository = repository;
    }

    public void addMedicalRecord(MedicalRecord record) {
        logger.debug("Ajout du dossier médical : {} {}", record.getFirstName(), record.getLastName());
        repository.add(record);
    }

    public boolean updateMedicalRecord(MedicalRecord updatedRecord) {
        logger.debug("Mise à jour du dossier médical : {} {}", updatedRecord.getFirstName(), updatedRecord.getLastName());
        return repository.update(updatedRecord);
    }

    public boolean deleteMedicalRecord(String firstName, String lastName) {
        logger.debug("Suppression du dossier médical : {} {}", firstName, lastName);
        return repository.delete(firstName, lastName);
    }
}
