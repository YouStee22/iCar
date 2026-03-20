package com.example.icar.models;

public class User {

    private int id;

    private String name;

    private String email;

    private String password;

    private boolean active;

    private boolean insurance_alert;

    private boolean inspection_alert;

    public User(int id, String name, String email, String password, boolean active) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.active = active;
    }

    public User(int id, String name, String email, String password, boolean active, boolean insurance_alert, boolean inspection_alert) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.active = active;
        this.insurance_alert = insurance_alert;
        this.inspection_alert = inspection_alert;
    }

    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public User() {                         //dlaczego musi byc bezparametrowy konstruktor???
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean isInsurance_alert() {
        return insurance_alert;
    }

    public void setInsurance_alert(boolean insurance_alert) {
        this.insurance_alert = insurance_alert;
    }

    public boolean isInspection_alert() {
        return inspection_alert;
    }

    public void setInspection_alert(boolean inspection_alert) {
        this.inspection_alert = inspection_alert;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", active=" + active +
                ", insurance_alert=" + insurance_alert +
                ", inspection_alert=" + inspection_alert +
                '}';
    }
}
