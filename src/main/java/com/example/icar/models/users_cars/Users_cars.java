package com.example.icar.models.users_cars;

public class Users_cars {

    private int user_id;

    private int car_id;

    public Users_cars(int user_id, int car_id) {
        this.user_id = user_id;
        this.car_id = car_id;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public int getCar_id() {
        return car_id;
    }

    public void setCar_id(int car_id) {
        this.car_id = car_id;
    }

    @Override
    public String toString() {
        return "Users_cars{" +
                "user_id=" + user_id +
                ", car_id=" + car_id +
                '}';
    }
}
