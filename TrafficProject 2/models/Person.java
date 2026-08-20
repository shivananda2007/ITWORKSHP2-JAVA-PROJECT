package models;

public class Person {
    private String name;
    private String licenseNumber;
    private String vehicleNumber;

    public Person(String name, String licenseNumber, String vehicleNumber) {
        this.name = name;
        this.licenseNumber = licenseNumber;
        this.vehicleNumber = vehicleNumber;
    }

    public String getName() { return name; }
    public String getLicenseNumber() { return licenseNumber; }
    public String getVehicleNumber() { return vehicleNumber; }

    @Override
    public String toString() {
        return "Name: " + name + " | License: " + licenseNumber + " | Vehicle: " + vehicleNumber;
    }
}