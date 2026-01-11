package com.safetynet.alerts.tests.service;

import com.safetynet.alerts.model.Person;
import com.safetynet.alerts.repository.FirestationRepository;
import com.safetynet.alerts.repository.PersonRepository;
import com.safetynet.alerts.service.PhoneAlertService;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PhoneAlertServiceTest {

    @Test
    void getPhoneNumbersByFirestation() {
        PersonRepository personRepo = mock(PersonRepository.class);
        FirestationRepository fireRepo = mock(FirestationRepository.class);

        Person p = new Person();
        p.setPhone("123");

        when(fireRepo.findAddressesByStation(1)).thenReturn(List.of("addr"));
        when(personRepo.findByAddresses(List.of("addr"))).thenReturn(List.of(p));

        PhoneAlertService service = new PhoneAlertService(personRepo, fireRepo);

        List<String> phones = service.getPhoneNumbersByFirestation(1);

        assertEquals(1, phones.size());
        assertEquals("123", phones.get(0));
    }
}

