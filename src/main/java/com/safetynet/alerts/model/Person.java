package com.safetynet.alerts.model;  

/**
 * Représente une personne dans le système SafetyNet.
 * Contient les informations personnelles, de contact et d'adresse.
 */
public class Person {
    private String firstName;  // Prénom de la personne
    private String lastName;   // Nom de la personne
    private String address;    // Adresse postale
    private String city;       // Ville de résidence
    private String zip;        // Code postal
    private String phone;      // Numéro de téléphone
    private String email;      // Adresse e-mail

    // Getters et setters pour chaque champ
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getZip() { return zip; }
    public void setZip(String zip) { this.zip = zip; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
