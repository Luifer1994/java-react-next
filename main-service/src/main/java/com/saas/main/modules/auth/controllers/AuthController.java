package com.saas.main.modules.auth.controllers;

import com.saas.main.global.utils.HttpResponse;
import com.saas.main.modules.auth.models.dto.LoginRequestDTO;
import com.saas.main.modules.auth.models.dto.LoginResponseDTO;
import com.saas.main.modules.auth.models.dto.ValidateEmailRequestDTO;
import com.saas.main.modules.auth.services.LoginService;
import com.saas.main.modules.auth.services.ValidateEmailService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
/* import org.springframework.web.bind.annotation.GetMapping; */
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final ValidateEmailService validateEmailService;
    private final LoginService loginService;

    @PostMapping("/validate-email")
    public ResponseEntity<Object> validateEmail(@RequestBody @Valid ValidateEmailRequestDTO request) {
        return HttpResponse.send("Email validation success", HttpStatus.OK, validateEmailService.execute(request.getEmail()));
    }

    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestBody @Valid LoginRequestDTO request) {
        LoginResponseDTO response = loginService.execute(request);
        return HttpResponse.send("Login success", HttpStatus.OK, response);
    }
}
