package com.example.icar.models;

import java.time.LocalDateTime;
import java.util.Date;

public class Expense {
    private int id;
    private int carId;
    private String text;
    private double price;
    private LocalDateTime date;

    public Expense() {
        this.date = LocalDateTime.now();
    }

    public Expense(int carId, String text, double price) {
        this.carId = carId;
        this.text = text;
        this.price = price;
        this.date = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCarId() {
        return carId;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "Expense{" +
                "id=" + id +
                ", carId=" + carId +
                ", text='" + text + '\'' +
                ", price=" + price +
                ", date=" + date +
                '}';
    }
}