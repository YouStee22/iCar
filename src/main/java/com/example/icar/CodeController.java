package com.example.icar;

import com.example.icar.models.code.Code;
import com.example.icar.service.AuthenticationCodeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/code")
@CrossOrigin("*")
public class CodeController {

    private final AuthenticationCodeService codeService;

    public CodeController(AuthenticationCodeService codeService) {
        this.codeService = codeService;
    }


    //Brak sprawdzania userId  DO ZROBIENIA
    @PostMapping()
    public void checkCode(@RequestBody Code code) {
        System.out.println(code);
        codeService.verifyCode(code);
    }

}
