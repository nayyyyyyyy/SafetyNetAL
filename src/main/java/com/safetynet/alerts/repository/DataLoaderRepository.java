package com.safetynet.alerts.repository;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.safetynet.alerts.model.Firestation;
import com.safetynet.alerts.model.MedicalRecord;
import com.safetynet.alerts.model.Person;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

@Service
public class DataLoaderRepository {

    private final PersonRepository personRepository;
    private final FirestationRepository firestationRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    public DataLoaderRepository(
            PersonRepository personRepository,
            FirestationRepository firestationRepository,
            MedicalRecordRepository medicalRecordRepository
    ) {
        this.personRepository = personRepository;
        this.firestationRepository = firestationRepository;
        this.medicalRecordRepository = medicalRecordRepository;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void loadData() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream is = getClass().getClassLoader().getResourceAsStream("data/safetynet.json");

            JsonNode root = mapper.readTree(is);

            List<Person> persons = Arrays.asList(mapper.treeToValue(root.get("person"), Person[].class));
            List<Firestation> firestations = Arrays.asList(mapper.treeToValue(root.get("firestations"), Firestation[].class));
            List<MedicalRecord> medicalRecords = Arrays.asList(mapper.treeToValue(root.get("medicalrecords"), MedicalRecord[].class));

            personRepository.add(persons);
            firestationRepository.add(firestations);
            medicalRecordRepository.add(medicalRecords);

            System.out.println("✅ Données chargées et réparties dans les repositories !");
        } catch (Exception e) {
            System.err.println("❌ Erreur lors du chargement des données : " + e.getMessage());
            e.printStackTrace();
        }
    }
}
