package com.example.icar.models;

import java.time.LocalDate;
import java.util.Arrays;

public class Car {
    private int id;
    private byte[] photo;
    private String name;
    private String model;
    private String registration;
    private String vin;
    private String fuel;
    private LocalDate insurance_date;
    private LocalDate inspection_date;
    private LocalDate first_registration;
    private int weight;
    private int curb_weight;
    private String tires;


    public Car() {
    }

    public Car(byte[] photo, String name, String model, String registration, String vin, String fuel, LocalDate insurance_date, LocalDate inspection_date, LocalDate first_registration, int weight, int curb_weight, String tires) {
        this.photo = photo;
        this.name = name;
        this.model = model;
        this.registration = registration;
        this.vin = vin;
        this.fuel = fuel;
        this.insurance_date = insurance_date;
        this.inspection_date = inspection_date;
        this.first_registration = first_registration;
        this.weight = weight;
        this.curb_weight = curb_weight;
        this.tires=tires;
    }

    public Car(byte[] photo, String name, String model, String vin, String fuel, LocalDate insurance_date) {
        this.photo = photo;
        this.name = name;
        this.model = model;
        this.vin = vin;
        this.fuel = fuel;
        this.insurance_date = insurance_date;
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

    public String getTires() {
        return tires;
    }

    public void setTires(String tires) {
        this.tires = tires;
    }

    public LocalDate getInsurance_date() {
        return insurance_date;
    }

    public void setInsurance_date(LocalDate insurance_date) {
        this.insurance_date = insurance_date;
    }

    public int getCurb_weight() {
        return curb_weight;
    }

    public void setCurb_weight(int curb_weight) {
        this.curb_weight = curb_weight;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public LocalDate getFirst_registration() {
        return first_registration;
    }

    public void setFirst_registration(LocalDate first_registration) {
        this.first_registration = first_registration;
    }

    public LocalDate getInspection_date() {
        return inspection_date;
    }

    public void setInspection_date(LocalDate inspection_date) {
        this.inspection_date = inspection_date;
    }

    public String getRegistration() {
        return registration;
    }

    public void setRegistration(String registration) {
        this.registration = registration;
    }

    // --- toString() ---

    @Override
    public String toString() {
        return "Car{" +
                "id=" + id +
                ", photo=" + Arrays.toString(photo) +
                ", name='" + name + '\'' +
                ", model='" + model + '\'' +
                ", registration='" + registration + '\'' +
                ", vin='" + vin + '\'' +
                ", fuel='" + fuel + '\'' +
                ", insurance_date=" + insurance_date +
                ", inspection_date=" + inspection_date +
                ", first_registration=" + first_registration +
                ", weight=" + weight +
                ", curb_weight=" + curb_weight +
                ", tires='" + tires + '\'' +
                '}';
    }
}
