package com.safetynet.alerts.tests.service;

import com.safetynet.alerts.model.Person;
import com.safetynet.alerts.repository.PersonRepository;
import com.safetynet.alerts.service.PersonService;

import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class PersonServiceTest {

    @Test
    void crudPerson() {
        PersonRepository repo = mock(PersonRepository.class);
        PersonService service = new PersonService(repo);

        Person p = new Person();

        service.addPerson(p);
        service.updatePerson(p);
        service.deletePerson("John", "Doe");

        verify(repo).add(p);
        verify(repo).update(p);
        verify(repo).delete("John", "Doe");
    }
}
