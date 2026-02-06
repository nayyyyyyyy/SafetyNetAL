package com.alexis.safetynet.repository;

import com.alexis.safetynet.model.Person;
import com.alexis.safetynet.util.DataReaderUtil;
import org.springframework.stereotype.Repository;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

@Repository
public class PersonRepository {

    private final DataReaderUtil reader;
    private final List<Person> persons;

    public PersonRepository(DataReaderUtil reader) throws IOException {
        this.reader = reader;
        this.persons = reader.getAllPersons();
    }

    // ✅ méthode centrale de validation
    private boolean isValid(Person p) {
        return p != null
                && p.getFirstName() != null
                && p.getLastName() != null;
    }

    public List<Person> getAll() {
        return persons.stream()
                .filter(this::isValid)
                .toList();
    }

    public Person getByName(String firstName, String lastName) {
        return persons.stream()
                .filter(this::isValid)
                .filter(p ->
                        Objects.equals(p.getFirstName(), firstName)
                                && Objects.equals(p.getLastName(), lastName))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Person not found: " + firstName + " " + lastName));
    }

    public Person save(Person person) {
        if (!isValid(person)) {
            throw new IllegalArgumentException("firstName and lastName are required");
        }
        persons.add(person);
        reader.writeAllPersons(persons);
        return person;
    }

    public Person update(Person person) {
        if (!isValid(person)) {
            throw new IllegalArgumentException("firstName and lastName are required");
        }

        Person personFound = getByName(person.getFirstName(), person.getLastName());

        personFound.setAddress(person.getAddress());
        personFound.setCity(person.getCity());
        personFound.setZip(person.getZip());
        personFound.setPhone(person.getPhone());
        personFound.setEmail(person.getEmail());

        reader.writeAllPersons(persons);
        return personFound;
    }

    public void remove(String firstName, String lastName) {
        Person person = getByName(firstName, lastName);
        persons.remove(person);
        reader.writeAllPersons(persons);
    }
}
