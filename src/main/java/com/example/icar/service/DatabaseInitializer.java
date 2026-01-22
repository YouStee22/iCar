package com.example.icar.service;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import org.jdbi.v3.core.Jdbi;

@Service
public class DatabaseInitializer {

    private final Jdbi jdbi;

    public DatabaseInitializer(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    @PostConstruct
    public void init() {                        //Flyway jako narzedzie         (do +/- 500 linijek kodu)
        jdbi.useHandle(handle -> {
            handle.execute("""
               CREATE TABLE IF NOT EXISTS cars (
                   id INT AUTO_INCREMENT PRIMARY KEY,
                   photo LONGBLOB,
                   name VARCHAR(100) NOT NULL,
                   model VARCHAR(100) NOT NULL,
                   vin VARCHAR(17) UNIQUE NOT NULL,
                   fuel VARCHAR(50) NOT NULL
               );
            """);


            handle.execute("""
               CREATE TABLE IF NOT EXISTS expenses (
                   id INT AUTO_INCREMENT PRIMARY KEY,
                   car_id INT NOT NULL,
                   text VARCHAR(255) NOT NULL,
                   price DOUBLE NOT NULL,
                   CONSTRAINT fk_car FOREIGN KEY (car_id) REFERENCES cars(id) ON DELETE CASCADE
               );
        """);


            handle.execute("""
              CREATE TABLE IF NOT EXISTS users (
                  id INT AUTO_INCREMENT PRIMARY KEY,
                  name VARCHAR(255) NOT NULL,
                  email VARCHAR(255) NOT NULL UNIQUE,
                  password VARCHAR(255) NOT NULL
              );
        """);
        });
    }
}
