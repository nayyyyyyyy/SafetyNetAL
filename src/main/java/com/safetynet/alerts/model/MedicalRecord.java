package com.safetynet.alerts.model;  


import java.util.List;

/**
 * Représente un dossier médical contenant les informations d'une personne :
 * date de naissance, médicaments et allergies.
 */
public class MedicalRecord {
    private String firstName;   // Prénom de la personne
    private String lastName;    // Nom de la personne
    private String birthdate;   // Date de naissance (format MM/dd/yyyy)
    private List<String> medications; // Liste des médicaments
    private List<String> allergies;   // Liste des allergies

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getBirthdate() { return birthdate; }
    public void setBirthdate(String birthdate) { this.birthdate = birthdate; }

    public List<String> getMedications() { return medications; }
    public void setMedications(List<String> medications) { this.medications = medications; }

    public List<String> getAllergies() { return allergies; }
    public void setAllergies(List<String> allergies) { this.allergies = allergies; }
	public int getAge() {
		// TODO Auto-generated method stub
		return 0;
	}
	public Object getMedicalRecords() {
		// TODO Auto-generated method stub
		return null;
	}
}
