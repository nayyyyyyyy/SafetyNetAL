package com.safetynet.alerts.service;

import org.springframework.stereotype.Service;

import com.safetynet.alerts.model.MedicalRecord;
import com.safetynet.alerts.model.Person;
import com.safetynet.alerts.repository.FirestationRepository;
import com.safetynet.alerts.repository.MedicalRecordRepository;
import com.safetynet.alerts.repository.PersonRepository;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class FireAlertService {
    private final PersonRepository personRepository;
    private final MedicalRecordRepository medicalRecordRepository;
    private final FirestationRepository firestationRepository;

    public FireAlertService(PersonRepository personRepository,
                           MedicalRecordRepository medicalRecordRepository,
                           FirestationRepository firestationRepository) {
        this.personRepository = personRepository;
        this.medicalRecordRepository = medicalRecordRepository;
        this.firestationRepository = firestationRepository;
    }

    public Map<String, Object> getFireInfoByAddress(String address) {
        List<Person> persons = personRepository.findByAddresses(address);
        int stationNumber = firestationRepository.findStationByAddress(address);

        List<Map<String, Object>> inhabitants = persons.stream()
            .map(person -> {
                MedicalRecord record = medicalRecordRepository.findByFirstNameAndLastName(person.getFirstName(), person.getLastName());
                Map<String, Object> info = new HashMap<>();
                info.put("firstName", person.getFirstName());
                info.put("lastName", person.getLastName());
                info.put("phone", person.getPhone());
                info.put("age", record != null ? record.getAge() : null);
                info.put("medicalRecords", record != null ? record.getMedicalRecords() : null);
                return info;
            })
            .collect(Collectors.toList());

        Map<String, Object> response = new HashMap<>();
        response.put("inhabitants", inhabitants);
        response.put("stationNumber", stationNumber);

        return response;
    }
}

