package model;

public class Dentist {

    private Integer id;
    private Integer licenseNumber;
    private String name;
    private String lastname;

    public Dentist(Integer id, Integer licenseNumber, String name, String lastname) {
        id = id;
        this.licenseNumber = licenseNumber;
        this.name = name;
        this.lastname = lastname;
    }

    public Dentist(Integer licenseNumber, String name, String lastname) {
        this.licenseNumber = licenseNumber;
        this.name = name;
        this.lastname = lastname;
    }

    public Dentist() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(Integer licenseNumber) {
        this.licenseNumber = licenseNumber;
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

    public String toString() {
        return " " + licenseNumber +
                ", " + name +
                " " + lastname + ".";
    }
}

