package com.example.icar.service;

import com.example.icar.dao.CodeDao;
import com.example.icar.dao.UserDeo;
import com.example.icar.models.code.Code;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class AuthenticationCodeService {

    private final CodeDao codeDao;

    private final UserDeo userDeo;

    private Random random = new Random();

    public AuthenticationCodeService(CodeDao codeDao, UserDeo userDeo) {
        this.codeDao = codeDao;
        this.userDeo = userDeo;
    }

    public int generateCode() {
        return  100000 + random.nextInt(900000);
    }

    public int generateAndAddVerificationCode(int userId) {
        int number = generateCode();

        System.out.println(number + "   " + "for user " + userId);
        Code code = new Code(userId, String.valueOf(number), LocalDateTime.now().plusMinutes(15), false);

        codeDao.insert(code);
        return number;
    }

    public boolean verifyCode(Code code) {
        Optional<Code> optionalCode = codeDao.findValidCode(code.getCode());

        if (optionalCode.isEmpty()) {
            return false;
        }

        Code dbCode = optionalCode.get();

        userDeo.activateUser(dbCode.getUserId());
        codeDao.deleteById(dbCode.getId());

        return true;
    }

}
