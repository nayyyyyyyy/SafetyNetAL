package com.safetynet.alerts.tests.service;

import com.safetynet.alerts.repository.PersonRepository;
import com.safetynet.alerts.service.CommunityEmailService;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CommunityEmailServiceTest {

    /*@Test
    void getEmailsByCity() {
        PersonRepository repo = mock(PersonRepository.class);
        when(repo.findByCity("Paris")).thenReturn(List.of("a@mail.com", null));

        CommunityEmailService service = new CommunityEmailService(repo);

        List<String> emails = service.getEmailsByCity("Paris");

        assertEquals(1, emails.size());
        assertEquals("a@mail.com", emails.get(0));
    }*/
}
