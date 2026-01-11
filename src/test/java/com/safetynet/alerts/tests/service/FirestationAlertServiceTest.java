package com.safetynet.alerts.tests.service;

import com.safetynet.alerts.model.MedicalRecord;
import com.safetynet.alerts.model.Person;
import com.safetynet.alerts.repository.FirestationRepository;
import com.safetynet.alerts.repository.MedicalRecordRepository;
import com.safetynet.alerts.repository.PersonRepository;
import com.safetynet.alerts.service.FirestationAlertService;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FirestationAlertServiceTest {

    @Test
    void getPersonsCoveredByFirestation() {
        FirestationRepository fireRepo = mock(FirestationRepository.class);
        PersonRepository personRepo = mock(PersonRepository.class);
        MedicalRecordRepository medicalRepo = mock(MedicalRecordRepository.class);

        Person child = new Person();
        child.setFirstName("Kid");
        child.setLastName("One");

        Person adult = new Person();
        adult.setFirstName("Adult");
        adult.setLastName("One");

        when(fireRepo.findAddressesByStation(1)).thenReturn(List.of("addr"));
        when(personRepo.findByAddresses(List.of("addr"))).thenReturn(List.of(child, adult));

        MedicalRecord childRecord = mock(MedicalRecord.class);
        when(childRecord.getAge()).thenReturn(10);

        when(medicalRepo.findByFirstNameAndLastName("Kid", "One")).thenReturn(childRecord);
        when(medicalRepo.findByFirstNameAndLastName("Adult", "One")).thenReturn(null);

        FirestationAlertService service =
                new FirestationAlertService(fireRepo, personRepo, medicalRepo);

        Map<String, Object> result = service.getPersonsCoveredByFirestation(1);

        assertEquals(1, result.get("childCount"));
        assertEquals(1, result.get("adultCount"));
    }
}
