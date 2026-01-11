package com.safetynet.alerts.service;

import com.safetynet.alerts.model.Person;
import com.safetynet.alerts.model.MedicalRecord;
import com.safetynet.alerts.repository.FirestationRepository;
import com.safetynet.alerts.repository.PersonRepository;
import com.safetynet.alerts.repository.MedicalRecordRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class FirestationAlertService {
    private final FirestationRepository firestationRepository;
    private final PersonRepository personRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    public FirestationAlertService(FirestationRepository firestationRepository,
                                  PersonRepository personRepository,
                                  MedicalRecordRepository medicalRecordRepository) {
        this.firestationRepository = firestationRepository;
        this.personRepository = personRepository;
        this.medicalRecordRepository = medicalRecordRepository;
    }

    public Map<String, Object> getPersonsCoveredByFirestation(int stationNumber) {
        // 1. Récupérer les adresses couvertes par la caserne
        List<String> addresses = firestationRepository.findAddressesByStation(stationNumber);

        // 2. Récupérer les personnes vivant à ces adresses
        List<Person> persons = personRepository.findByAddresses(addresses);

        // 3. Calculer le nombre d'adultes et d'enfants
        int adultCount = 0;
        int childCount = 0;
        for (Person person : persons) {
            MedicalRecord record = medicalRecordRepository.findByFirstNameAndLastName(person.getFirstName(), person.getLastName());
            if (record != null && record.getAge() <= 18) {
                childCount++;
            } else {
                adultCount++;
            }
        }

        // 4. Construire la réponse
        Map<String, Object> response = new HashMap<>();
        response.put("persons", persons);
        response.put("adultCount", adultCount);
        response.put("childCount", childCount);

        return response;
    }
}

