package com.safetynet.alerts.tests.service;

import com.safetynet.alerts.model.MedicalRecord;
import com.safetynet.alerts.model.Person;
import com.safetynet.alerts.repository.MedicalRecordRepository;
import com.safetynet.alerts.repository.PersonRepository;
import com.safetynet.alerts.service.ChildAlertService;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ChildAlertServiceTest {

    @Test
    void getChildrenByAddress() {
        PersonRepository personRepo = mock(PersonRepository.class);
        MedicalRecordRepository medicalRepo = mock(MedicalRecordRepository.class);

        Person child = new Person();
        child.setFirstName("John");
        child.setLastName("Doe");

        Person adult = new Person();
        adult.setFirstName("Jane");
        adult.setLastName("Doe");

        when(personRepo.findByAddresses("addr")).thenReturn(List.of(child, adult));

        MedicalRecord childRecord = mock(MedicalRecord.class);
        when(childRecord.getAge()).thenReturn(10);

        MedicalRecord adultRecord = mock(MedicalRecord.class);
        when(adultRecord.getAge()).thenReturn(30);

        when(medicalRepo.findByFirstNameAndLastName("John", "Doe")).thenReturn(childRecord);
        when(medicalRepo.findByFirstNameAndLastName("Jane", "Doe")).thenReturn(adultRecord);

        ChildAlertService service = new ChildAlertService(personRepo, medicalRepo);
        List<Map<String, Object>> result = service.getChildrenByAddress("addr");

        assertEquals(1, result.size());
        assertEquals("John", result.get(0).get("firstName"));
    }
}
