package com.safetynet.alerts.controller;

import com.safetynet.alerts.model.Person;
import com.safetynet.alerts.service.PersonService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/person")
public class PersonController {

    private static final Logger logger = LoggerFactory.getLogger(PersonController.class);

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @PostMapping
    public String add(@RequestBody Person person) {
        logger.info("Requête POST /person");
        personService.addPerson(person);
        return "Personne ajoutée avec succès.";
    }

    @PutMapping
    public String update(@RequestBody Person updatedPerson) {
        logger.info("Requête PUT /person");
        boolean updated = personService.updatePerson(updatedPerson);
        return updated ? "Personne mise à jour avec succès." : "Personne introuvable.";
    }

    @DeleteMapping
    public String delete(@RequestParam String firstName, @RequestParam String lastName) {
        logger.info("Requête DELETE /person");
        boolean deleted = personService.deletePerson(firstName, lastName);
        return deleted ? "Personne supprimée avec succès." : "Personne introuvable.";
    }
}
