package com.safetynet.alerts.service;

import org.springframework.stereotype.Service;

import com.safetynet.alerts.repository.PersonRepository;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class CommunityEmailService {
    private final PersonRepository personRepository;

    public CommunityEmailService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public List<String> getEmailsByCity(String city) {
        return personRepository.findByCity(city).stream()
            .filter(Objects::nonNull) // Filtre les emails null
            .collect(Collectors.toList());
    }
}


