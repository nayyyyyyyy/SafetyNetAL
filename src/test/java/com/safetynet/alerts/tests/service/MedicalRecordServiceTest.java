package com.safetynet.alerts.tests.service;

import com.safetynet.alerts.model.MedicalRecord;
import com.safetynet.alerts.repository.MedicalRecordRepository;
import com.safetynet.alerts.service.MedicalRecordService;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class MedicalRecordServiceTest {

    @Test
    void crudMedicalRecord() {
        MedicalRecordRepository repo = mock(MedicalRecordRepository.class);
        MedicalRecordService service = new MedicalRecordService(repo);

        MedicalRecord record = new MedicalRecord();

        service.addMedicalRecord(record);
        service.updateMedicalRecord(record);
        service.deleteMedicalRecord("John", "Doe");

        verify(repo).add(record);
        verify(repo).update(record);
        verify(repo).delete("John", "Doe");
    }
}
