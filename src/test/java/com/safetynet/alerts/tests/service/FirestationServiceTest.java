package com.safetynet.alerts.tests.service;

import com.safetynet.alerts.model.Firestation;
import com.safetynet.alerts.repository.FirestationRepository;
import com.safetynet.alerts.service.FirestationService;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class FirestationServiceTest {

    @Test
    void crudFirestation() {
        FirestationRepository repo = mock(FirestationRepository.class);
        FirestationService service = new FirestationService(repo);

        Firestation fs = new Firestation();

        service.addFirestation(fs);
        service.updateFirestation(fs);
        service.deleteFirestation("addr");

        verify(repo).add(fs);
        verify(repo).update(fs);
        verify(repo).delete("addr");
    }
}
