package com.safetynet.alerts.controller;

import com.safetynet.alerts.model.MedicalRecord;
import com.safetynet.alerts.service.MedicalRecordService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/medicalRecord")
public class MedicalRecordController {

    private static final Logger logger = LoggerFactory.getLogger(MedicalRecordController.class);

    private final MedicalRecordService medicalRecordService;

    public MedicalRecordController(MedicalRecordService medicalRecordService) {
        this.medicalRecordService = medicalRecordService;
    }

    @PostMapping
    public String add(@RequestBody MedicalRecord record) {
        logger.info("Requête POST /medicalRecord");
        medicalRecordService.addMedicalRecord(record);
        return "Dossier médical ajouté.";
    }

    @PutMapping
    public String update(@RequestBody MedicalRecord updatedRecord) {
        logger.info("Requête PUT /medicalRecord");
        boolean updated = medicalRecordService.updateMedicalRecord(updatedRecord);
        return updated ? "Dossier médical mis à jour." : "Dossier médical introuvable.";
    }

    @DeleteMapping
    public String delete(@RequestParam String firstName, @RequestParam String lastName) {
        logger.info("Requête DELETE /medicalRecord");
        boolean deleted = medicalRecordService.deleteMedicalRecord(firstName, lastName);
        return deleted ? "Dossier médical supprimé." : "Dossier médical introuvable.";
    }
}
