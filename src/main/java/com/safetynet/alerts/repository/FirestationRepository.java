package com.safetynet.alerts.repository;

import com.safetynet.alerts.model.Firestation;

import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class FirestationRepository {

    private final DataLoaderRepository dataLoader;

    public FirestationRepository(DataLoaderRepository dataLoader) {
        this.dataLoader = dataLoader;
    }

    public void add(Firestation firestation) {
        dataLoader.getFirestations().add(firestation);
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

	public List<String> findAddressesByStation(int stationNumber) {
		// TODO Auto-generated method stub
		return null;
	}

	public int findStationByAddress(String address) {
		// TODO Auto-generated method stub
		return 0;
	}

}

