package com.example.icar.models.car;

public class Car {
    private int id;
    private byte[] photo;
    private String name;
    private String model;
    private String vin;
    private String fuel;

    public Car() {
    }

    public Car(byte[] photo, String name, String model, String vin, String fuel) {
        this.photo = photo;
        this.name = name;
        this.model = model;
        this.vin = vin;
        this.fuel = fuel;
    }

    public Car(int id, byte[] photo, String name, String model, String vin, String fuel) {
        this.id = id;
        this.photo = photo;
        this.name = name;
        this.model = model;
        this.vin = vin;
        this.fuel = fuel;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public byte[] getPhoto() {
        return photo;
    }

    public void setPhoto(byte[] photo) {
        this.photo = photo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public String getFuel() {
        return fuel;
    }

    public void setFuel(String fuel) {
        this.fuel = fuel;
    }

    // --- toString() ---
    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", model='" + model + '\'' +
                ", vin='" + vin + '\'' +
                ", fuel='" + fuel + '\'' +
                '}';
    }
}
