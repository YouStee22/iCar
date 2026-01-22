package com.example.icar.models;

public class CarDoesNotExistException extends RuntimeException {
    public CarDoesNotExistException(String message) {
        super(message);
    }
}
