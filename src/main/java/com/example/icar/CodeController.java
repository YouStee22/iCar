package com.example.icar;

import com.example.icar.models.Code;
import com.example.icar.service.AuthenticationCodeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/code")
public class CodeController {

    private final AuthenticationCodeService codeService;

    public CodeController(AuthenticationCodeService codeService) {
        this.codeService = codeService;
    }

    @PostMapping()
    public void checkCode(@RequestBody Code code) throws Exception {
        codeService.verifyCode(code);
    }
}
