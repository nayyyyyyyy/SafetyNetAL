package com.safetynet.alerts.service;

import org.springframework.stereotype.Service;

import com.safetynet.alerts.model.MedicalRecord;
import com.safetynet.alerts.model.Person;
import com.safetynet.alerts.repository.MedicalRecordRepository;
import com.safetynet.alerts.repository.PersonRepository;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ChildAlertService {
    private final PersonRepository personRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    public ChildAlertService(PersonRepository personRepository,
                            MedicalRecordRepository medicalRecordRepository) {
        this.personRepository = personRepository;
        this.medicalRecordRepository = medicalRecordRepository;
    }

    public List<Map<String, Object>> getChildrenByAddress(String address) {
        List<Person> persons = personRepository.findByAddresses(address);
        List<Map<String, Object>> children = new ArrayList<>();

        for (Person person : persons) {
            MedicalRecord record = medicalRecordRepository.findByFirstNameAndLastName(person.getFirstName(), person.getLastName());
            if (record != null && record.getAge() <= 18) {
                Map<String, Object> childInfo = new HashMap<>();
                childInfo.put("firstName", person.getFirstName());
                childInfo.put("lastName", person.getLastName());
                childInfo.put("age", record.getAge());
                childInfo.put("householdMembers", persons.stream()
                    .filter(p -> !p.equals(person))
                    .map(p -> p.getFirstName() + " " + p.getLastName())
                    .collect(Collectors.toList()));
                children.add(childInfo);
            }
        }

        return children;
    }
}
