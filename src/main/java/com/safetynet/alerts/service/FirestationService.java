package com.safetynet.alerts.service;

import com.safetynet.alerts.model.Firestation;
import com.safetynet.alerts.repository.FirestationRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class FirestationService {

    private static final Logger logger = LoggerFactory.getLogger(FirestationService.class);

    private final FirestationRepository repository;

    public FirestationService(FirestationRepository repository) {
        this.repository = repository;
    }

    public void addFirestation(Firestation firestation) {
        logger.debug("Ajout de la caserne : {}", firestation.getAddress());
        repository.add(firestation);
    }

    public boolean updateFirestation(Firestation updatedFirestation) {
        logger.debug("Mise à jour de la caserne : {}", updatedFirestation.getAddress());
        return repository.update(updatedFirestation);
    }

    public boolean deleteFirestation(String address) {
        logger.debug("Suppression de la caserne : {}", address);
        return repository.delete(address);
    }
    
}


