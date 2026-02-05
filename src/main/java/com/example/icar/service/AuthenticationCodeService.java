package com.example.icar.service;

import com.example.icar.dao.CodesDao;
import com.example.icar.dao.UsersDao;
import com.example.icar.models.Code;
import com.example.icar.models.exceptions.UnvalidAuthenticationCode;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
public class AuthenticationCodeService {

    private final CodesDao codesDao;

    private final UsersDao usersDao;

    private Random random = new Random();

    public AuthenticationCodeService(CodesDao codesDao, UsersDao usersDao) {
        this.codesDao = codesDao;
        this.usersDao = usersDao;
    }

    public int generateCode() {
        return  100000 + random.nextInt(900000);
    }

    public int generateAndAddVerificationCode(int userId) {
        int number = generateCode();

        System.out.println(number + "   " + "for user " + userId);
        Code code = new Code(userId, String.valueOf(number), LocalDateTime.now().plusMinutes(15), false);

        codesDao.insert(code);
        return number;
    }

    public boolean verifyCode(Code code) throws Exception {
        Optional<Code> optionalCode = codesDao.findValidCode(code.getCode());

        if (optionalCode.isEmpty()) {
            throw new UnvalidAuthenticationCode("Code " + code.getCode() + " is not valid");
        }

        Code dbCode = optionalCode.get();

        usersDao.activateUser(dbCode.getUserId());
        codesDao.deleteById(dbCode.getId());

        return true;
    }

}
