package com.safetynet.alerts.tests.service;

import com.safetynet.alerts.model.MedicalRecord;
import com.safetynet.alerts.model.Person;
import com.safetynet.alerts.repository.FirestationRepository;
import com.safetynet.alerts.repository.MedicalRecordRepository;
import com.safetynet.alerts.repository.PersonRepository;
import com.safetynet.alerts.service.FireAlertService;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FireAlertServiceTest {

    @Test
    void getFireInfoByAddress() {
        PersonRepository personRepo = mock(PersonRepository.class);
        MedicalRecordRepository medicalRepo = mock(MedicalRecordRepository.class);
        FirestationRepository fireRepo = mock(FirestationRepository.class);

        Person p = new Person();
        p.setFirstName("John");
        p.setLastName("Doe");
        p.setPhone("123");

        when(personRepo.findByAddresses("addr")).thenReturn(List.of(p));
        when(fireRepo.findStationByAddress("addr")).thenReturn(1);

        MedicalRecord record = mock(MedicalRecord.class);
        when(record.getAge()).thenReturn(40);

        when(medicalRepo.findByFirstNameAndLastName("John", "Doe")).thenReturn(record);

        FireAlertService service = new FireAlertService(personRepo, medicalRepo, fireRepo);

        Map<String, Object> result = service.getFireInfoByAddress("addr");

        assertEquals(1, result.get("stationNumber"));
        assertEquals(1, ((List<?>) result.get("inhabitants")).size());
    }
}
