package com.yourname.medicineapp;

public class Store {
    private String name;
    private String address;
    private double distanceKm;
    private String availability;
    private String price;
    private String phone;
    private String hours;

    public Store(String name, String address, double distanceKm,
                 String availability, String price, String phone, String hours) {
        this.name = name;
        this.address = address;
        this.distanceKm = distanceKm;
        this.availability = availability;
        this.price = price;
        this.phone = phone;
        this.hours = hours;
    }

    // Getters
    public String getName() { return name; }
    public String getAddress() { return address; }
    public double getDistanceKm() { return distanceKm; }
    public String getDistance() { return String.format("%.1f km", distanceKm); }
    public String getAvailability() { return availability; }
    public String getPrice() { return price; }
    public String getPhone() { return phone; }
    public String getHours() { return hours; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setAddress(String address) { this.address = address; }
    public void setDistanceKm(double distanceKm) { this.distanceKm = distanceKm; }
    public void setAvailability(String availability) { this.availability = availability; }
    public void setPrice(String price) { this.price = price; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setHours(String hours) { this.hours = hours; }
}
