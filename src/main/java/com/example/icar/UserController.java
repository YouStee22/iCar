package com.example.icar;

import com.example.icar.models.user.User;
import com.example.icar.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = "*", exposedHeaders = "token")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    //strony
    //endpoint do logowania ma zwracac ustalony text (token) dla uzytkownikow i ten text dołączać do endpointow celem autentykacji
    //token dołączamy do headers ( nazwa - np. token)
    //dodanie uzytkownikow tabela i controller

    //endpointt register i logj nbez autentykacji
    // i rejestracji

    @PostMapping()                          //jak rozwiązać sytuacje z hasłem i jego kodowanie
    public ResponseEntity<User> getUser(@RequestBody User user) {
        return userService.getUser(user);
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        return userService.registerUser(user);
    }

}
