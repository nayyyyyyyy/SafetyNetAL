package com.safetynet.alerts.service;

import org.springframework.stereotype.Service;

import com.safetynet.alerts.model.Person;
import com.safetynet.alerts.repository.FirestationRepository;
import com.safetynet.alerts.repository.PersonRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PhoneAlertService {
    private final PersonRepository personRepository;
    private final FirestationRepository firestationRepository;

    public PhoneAlertService(PersonRepository personRepository,
                            FirestationRepository firestationRepository) {
        this.personRepository = personRepository;
        this.firestationRepository = firestationRepository;
    }

    public List<String> getPhoneNumbersByFirestation(int stationNumber) {
        List<String> addresses = firestationRepository.findAddressesByStation(stationNumber);
        List<Person> persons = personRepository.findByAddresses(addresses);
        return persons.stream()
            .map(Person::getPhone)
            .collect(Collectors.toList());
    }
}
