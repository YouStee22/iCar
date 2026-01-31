package com.example.icar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class ICarApplication {

    public static void main(String[] args) {
        SpringApplication.run(ICarApplication.class, args);
    }

    @Bean                                               //Czy tak jest okej? raczej powinna byc tylko main
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
