package com.safetynet.alerts.service;

import com.safetynet.alerts.model.Person;
import com.safetynet.alerts.repository.PersonRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PersonService {

    private static final Logger logger = LoggerFactory.getLogger(PersonService.class);

    private final PersonRepository repository;

    public PersonService(PersonRepository repository) {
        this.repository = repository;
    }

    public void addPerson(Person person) {
        logger.debug("Ajout de la personne : {} {}", person.getFirstName(), person.getLastName());
        repository.add(person);
    }

    public boolean updatePerson(Person updatedPerson) {
        logger.debug("Mise à jour de la personne : {} {}", updatedPerson.getFirstName(), updatedPerson.getLastName());
        return repository.update(updatedPerson);
    }

    public boolean deletePerson(String firstName, String lastName) {
        logger.debug("Suppression de la personne : {} {}", firstName, lastName);
        return repository.delete(firstName, lastName);
    }
    

}
