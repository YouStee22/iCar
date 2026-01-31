package com.example.icar.models.exceptions;

public class CarDoesNotExistException extends RuntimeException {
    public CarDoesNotExistException(String message) {
        super(message);
    }
}
