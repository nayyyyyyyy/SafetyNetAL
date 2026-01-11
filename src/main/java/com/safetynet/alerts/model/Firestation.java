package com.safetynet.alerts.model;  

public class Firestation {

    //Adresse couverte par une caserne de pompiers
    private String address;

    //Numéro de la caserne responsable de cette adresse
    private String station;


    public Firestation() {
		// TODO Auto-generated constructor stub
	}

	public String getAddress() { 
        return address; 
    }

    public void setAddress(String address) { 
        this.address = address; 
    }

    public String getStation() { 
        return station; 
    }

    public void setStation(String station) { 
        this.station = station; 
    }
}
