package com.safetynet.alerts.repository;

import com.safetynet.alerts.model.Firestation;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class FirestationRepository {

    private final DataLoaderRepository dataLoader;

    public FirestationRepository(DataLoaderRepository dataLoader) {
        this.dataLoader = dataLoader;
    }

    public void add(Firestation firestation) {
        dataLoader.getFirestation().add(firestation);
    }

    public boolean update(Firestation updated) {
        for (Firestation fs : dataLoader.getFirestations()) {
            if (fs.getAddress().equalsIgnoreCase(updated.getAddress())) {
                fs.setStation(updated.getStation());
                return true;
            }
        }
        return false;
    }

    public boolean delete(String address) {
        return dataLoader.getFirestations().removeIf(
            f -> f.getAddress().equalsIgnoreCase(address)
        );
    }
}

