package com.safetynet.alerts.service;

import org.springframework.stereotype.Service;

import com.safetynet.alerts.model.MedicalRecord;
import com.safetynet.alerts.model.Person;
import com.safetynet.alerts.repository.MedicalRecordRepository;
import com.safetynet.alerts.repository.PersonRepository;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class PersonInfoService {
    private final PersonRepository personRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    public PersonInfoService(PersonRepository personRepository,
                            MedicalRecordRepository medicalRecordRepository) {
        this.personRepository = personRepository;
        this.medicalRecordRepository = medicalRecordRepository;
    }

    public List<Map<String, Object>> getPersonInfoByLastName(String lastName) {
        List<Person> persons = personRepository.findByLastName(lastName);
        return persons.stream()
            .map(person -> {
                MedicalRecord record = medicalRecordRepository.findByFirstNameAndLastName(person.getFirstName(), person.getLastName());
                Map<String, Object> info = new HashMap<>();
                info.put("firstName", person.getFirstName());
                info.put("lastName", person.getLastName());
                info.put("address", person.getAddress());
                info.put("email", person.getEmail());
                info.put("age", record != null ? record.getAge() : null);
                info.put("medicalRecords", record != null ? record.getMedicalRecords() : null);
                return info;
            })
            .collect(Collectors.toList());
    }
}

