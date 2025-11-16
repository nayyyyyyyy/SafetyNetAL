package com.safetynet.alerts.repository;

import com.safetynet.alerts.model.Person;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PersonRepository {

    private final DataLoaderRepository dataLoader;

    public PersonRepository(DataLoaderRepository dataLoader) {
        this.dataLoader = dataLoader;
    }

    public void add(Person person) {
        dataLoader.getPersons().add(person);
    }

    public boolean update(Person updated) {
        List<Person> list = dataLoader.getPersons();

        for (Person p : list) {
            if (p.getFirstName().equalsIgnoreCase(updated.getFirstName())
                    && p.getLastName().equalsIgnoreCase(updated.getLastName())) {

                p.setAddress(updated.getAddress());
                p.setCity(updated.getCity());
                p.setZip(updated.getZip());
                p.setPhone(updated.getPhone());
                p.setEmail(updated.getEmail());
                return true;
            }
        }
        return false;
    }

    public boolean delete(String firstName, String lastName) {
        return dataLoader.getPersons().removeIf(
                p -> p.getFirstName().equalsIgnoreCase(firstName)
                        && p.getLastName().equalsIgnoreCase(lastName)
        );
    }
