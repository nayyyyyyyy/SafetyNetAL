package com.safetynet.alerts.controller;

import com.safetynet.alerts.model.Firestation;
import com.safetynet.alerts.service.FirestationService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur REST pour la gestion des correspondances adresses–casernes.
 * Fournit des endpoints pour les opérations CRUD sur les mappings firestation/address.
 */
@RestController
@RequestMapping("/firestation")
public class FirestationController {

    private final FirestationService firestationService;
    private static final Logger logger = LoggerFactory.getLogger(FirestationController.class);

    public FirestationController(FirestationService firestationService) {
        this.firestationService = firestationService;
    }

    @PostMapping
    public String add(@RequestBody Firestation firestation) {
        logger.info("Ajout firestation {}", firestation);
        firestationService.addFirestation(firestation);
        return "Caserne ajoutée.";
    }

    @PutMapping
    public String update(@RequestBody Firestation firestation) {
        logger.info("Mise à jour caserne pour {}", firestation.getAddress());
        boolean ok = firestationService.updateFirestation(firestation);
        return ok ? "Mise à jour effectuée." : "Adresse non trouvée.";
    }

    @DeleteMapping
    public String delete(@RequestParam String address) {
        logger.info("Suppression caserne pour {}", address);
        boolean ok = firestationService.deleteFirestation(address);
        return ok ? "Suppression effectuée." : "Adresse non trouvée.";
    }
}
