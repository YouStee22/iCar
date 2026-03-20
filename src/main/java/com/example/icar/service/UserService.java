package com.example.icar.service;

import com.example.icar.dao.UsersDao;
import com.example.icar.models.User;
import com.example.icar.service.email.EmailClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Optional;

@Service
public class UserService {

    private final UsersDao userDao;

    private final EmailClient emailClient;

    private final AuthenticationCodeService codeService;

    private final BCryptPasswordEncoder passwordEncoder;            //sprawdzić czy umiesznei tego w iCarApp jest ok

    final String newToken = "token";

    public UserService(UsersDao userDao, EmailClient emailClient, AuthenticationCodeService codeService, BCryptPasswordEncoder passwordEncoder) {
        this.userDao = userDao;
        this.emailClient = emailClient;
        this.codeService = codeService;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public ResponseEntity<User> getUser(User user) {
        Optional<User> optionalUser = userDao.getUserByEmail(user);
        System.out.println(optionalUser);

        if (optionalUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        User userFromDb = optionalUser.get();

        boolean passwordMatches = passwordEncoder.matches(
                user.getPassword(),
                userFromDb.getPassword()
        );

        if (!passwordMatches)
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();

        if (!userFromDb.isActive())
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();

        userFromDb.setPassword(null);

        return ResponseEntity.ok()
                .header("Authorization", newToken)
                .header("Access-Control-Expose-Headers", "Authorization")
                .body(userFromDb);
    }

    public ResponseEntity<?> registerUser(User user) {
        if (userDao.existsByEmail(user.getEmail())) {
            System.out.println("Uzytkownik istneije");
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("Email already exists");

        } else {
            System.out.println("Dodaje uzytkownika");

            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            String hash = encoder.encode(user.getPassword());

            user.setPassword(hash);

            int userId = userDao.addUser(user);
            int generatedCode = codeService.generateAndAddVerificationCode(userId);
            emailClient.sendVerificationCode(user, generatedCode);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(user);
        }
    }

    public ResponseEntity<?> updateUser(User user) {
        userDao.updateUserSettings(user);
        return ResponseEntity.ok(user);
    }

}
