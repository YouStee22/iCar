package com.example.icar.service;

import com.example.icar.dao.UserDeo;
import com.example.icar.models.user.User;
import com.example.icar.service.emailService.EmailSender;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserDeo userDao;

    private final AuthenticationCodeService codeService;

    final String newToken = "token";

    public UserService(UserDeo userDao, AuthenticationCodeService codeService) {
        this.userDao = userDao;
        this.codeService = codeService;
    }

    public ResponseEntity<User> getUser(User user) {
        Optional<User> optionalUser = userDao.getUserByEmail(user);

        if (optionalUser.isPresent()) {
            User user1 = optionalUser.get();

            if (user1.isActive())
                return ResponseEntity
                        .ok()
                        .header("token", newToken)
                        .body(optionalUser.get());
            else {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }
        } else {
            System.out.println("Bład z danymi uzytkownika 'UserService.class'");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    public ResponseEntity<?> registerUser(User user) {
        if (userDao.existsByEmail(user.getEmail())) {
            System.out.println("Uzytkownik istneije");
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("Email already exists");

        } else {
            System.out.println("Dodaje uzytkownika");

            int userId = userDao.addUser(user);
            int generatedCode = codeService.generateAndAddVerificationCode(userId);
            new EmailSender(user.getEmail(), user.getName(), generatedCode);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(user);
        }
    }
}
