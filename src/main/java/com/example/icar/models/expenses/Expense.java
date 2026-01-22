package com.example.icar.models.expenses;

public class Expense {
    private int id;
    private int carId;
    private String text;
    private double price;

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

    public Expense() {}

    public Expense(int carId, String text, double price) {
        this.carId = carId;
        this.text = text;
        this.price = price;
    }

    @Override
    public String toString() {
        return "CarDetail{" +
                "id=" + id +
                ", carId=" + carId +
                ", text='" + text + '\'' +
                ", price=" + price +
                '}';
    }
}