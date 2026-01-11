package com.safetynet.alerts.repository;

import com.safetynet.alerts.model.MedicalRecord;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MedicalRecordRepository {

    private final DataLoaderRepository dataLoader;

    public MedicalRecordRepository(DataLoaderRepository dataLoader) {
        this.dataLoader = dataLoader;
    }

    public void add(MedicalRecord record) {
        dataLoader.getMedicalRecords().add(record);
    }

    public boolean update(MedicalRecord updated) {
        List<MedicalRecord> list = dataLoader.getMedicalRecords();

        for (MedicalRecord r : list) {
            if (r.getFirstName().equalsIgnoreCase(updated.getFirstName())
                    && r.getLastName().equalsIgnoreCase(updated.getLastName())) {

                r.setBirthdate(updated.getBirthdate());
                r.setMedications(updated.getMedications());
                r.setAllergies(updated.getAllergies());
                return true;
            }
        }
        return false;
    }

    public boolean delete(String firstName, String lastName) {
        return dataLoader.getMedicalRecords().removeIf(
                r -> r.getFirstName().equalsIgnoreCase(firstName)
                        && r.getLastName().equalsIgnoreCase(lastName)
        );
    }

	public MedicalRecord findByFirstNameAndLastName(String firstName, String lastName) {
		// TODO Auto-generated method stub
		return null;
	}
}
