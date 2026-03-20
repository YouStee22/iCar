package com.example.icar.models;
import java.time.LocalDateTime;
import java.time.ZoneId;


public class Expense {
    private int id;
    private int carId;
    private String text;
    private double price;
    private LocalDateTime date;
    private String payer_user_ids;
    private String split_values;

    public Expense(int id, int carId, String text, double price, LocalDateTime date, String payer_user_ids, String split_values) {
        this.id = id;
        this.carId = carId;
        this.text = text;
        this.price = price;
        this.date = LocalDateTime.now(ZoneId.of("Europe/Warsaw"));
        this.payer_user_ids = payer_user_ids;
        this.split_values = split_values;
    }

    public Expense(int id, int carId, String text, double price, LocalDateTime date, String payer_user_ids) {
        this.id = id;
        this.carId = carId;
        this.text = text;
        this.price = price;
        this.date = LocalDateTime.now(ZoneId.of("Europe/Warsaw"));
        this.payer_user_ids = payer_user_ids;

    }

    public Expense(int id, String text, double price) {
        this.id = id;
        this.text = text;
        this.price = price;
        this.date = LocalDateTime.now(ZoneId.of("Europe/Warsaw"));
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

    public Expense() {}

    public LocalDateTime getDate() { return date; }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public String getPayer_user_ids() {
        return payer_user_ids;
    }

    public void setPayer_user_ids(String payer_user_ids) {
        this.payer_user_ids = payer_user_ids;
    }

    public String getSplit_values() {
        return split_values;
    }

    public void setSplit_values(String split_values) {
        this.split_values = split_values;
    }

    @Override
    public String toString() {
        return "Expense{" +
                "id=" + id +
                ", carId=" + carId +
                ", text='" + text + '\'' +
                ", price=" + price +
                ", date=" + date +
                ", payer_user_ids='" + payer_user_ids + '\'' +
                ", split_values='" + split_values + '\'' +
                '}';
    }
}