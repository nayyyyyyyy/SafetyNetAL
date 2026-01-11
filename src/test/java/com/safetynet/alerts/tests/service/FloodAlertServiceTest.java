package com.safetynet.alerts.tests.service;

import com.safetynet.alerts.model.Person;
import com.safetynet.alerts.repository.FirestationRepository;
import com.safetynet.alerts.repository.MedicalRecordRepository;
import com.safetynet.alerts.repository.PersonRepository;
import com.safetynet.alerts.service.FloodAlertService;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FloodAlertServiceTest {

    @Test
    void getHouseholdsByStations() {
        FirestationRepository fireRepo = mock(FirestationRepository.class);
        PersonRepository personRepo = mock(PersonRepository.class);
        MedicalRecordRepository medicalRepo = mock(MedicalRecordRepository.class);

        Person p = new Person();
        p.setFirstName("John");

        when(fireRepo.findAddressesByStation(1)).thenReturn(List.of("addr"));
        when(personRepo.findByAddress("addr")).thenReturn(List.of(p));

        FloodAlertService service =
                new FloodAlertService(personRepo, medicalRepo, fireRepo);

        Map<String, List<Map<String, Object>>> result =
                service.getHouseholdsByStations(List.of(1));

        assertTrue(result.containsKey("addr"));
    }
}

