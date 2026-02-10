package model;

import java.time.LocalDate;

public class Patient {
    private Integer id;
    private String name;
    private String lastname;
    private String cardIdentity;
    private LocalDate admissionDate;

    public Patient(Integer id, String name, String lastname, String cardIdentity, LocalDate admissionDate) {
        this.id = id;
        this.name = name;
        this.lastname = lastname;
        this.cardIdentity = cardIdentity;
        this.admissionDate = admissionDate;
    }

    public Patient(String name, String lastname, String cardIdentity,LocalDate admissionDate) {
        this.name = name;
        this.lastname = lastname;
        this.cardIdentity = cardIdentity;
        this.admissionDate = admissionDate;

    }

    public Patient(){ }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getCardIdentity() {
        return cardIdentity;
    }

    public void setCardIdentity(String cardIdentity) {
        this.cardIdentity = cardIdentity;
    }

    public LocalDate getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(LocalDate admissionDate) {
        this.admissionDate = admissionDate;
    }

    public String toString() {
        return " " + cardIdentity +
                ", " + name +
                " " + lastname + ".";
    }
}
