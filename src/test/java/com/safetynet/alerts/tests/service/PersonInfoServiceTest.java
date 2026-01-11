package com.safetynet.alerts.tests.service;

import com.safetynet.alerts.model.Person;
import com.safetynet.alerts.repository.MedicalRecordRepository;
import com.safetynet.alerts.repository.PersonRepository;
import com.safetynet.alerts.service.PersonInfoService;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PersonInfoServiceTest {

    @Test
    void getPersonInfoByLastName() {
        PersonRepository personRepo = mock(PersonRepository.class);
        MedicalRecordRepository medicalRepo = mock(MedicalRecordRepository.class);

        Person p = new Person();
        p.setFirstName("John");
        p.setLastName("Doe");

        when(personRepo.findByLastName("Doe")).thenReturn(List.of(p));

        PersonInfoService service = new PersonInfoService(personRepo, medicalRepo);

        assertEquals(1, service.getPersonInfoByLastName("Doe").size());
    }
}
