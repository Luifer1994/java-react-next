package com.saas.main.modules.users.controllers;

import com.saas.main.global.utils.HttpResponse;
import com.saas.main.modules.users.models.dto.UserRequestDTO;
import com.saas.main.modules.users.models.dto.UserResponseDTO;
import com.saas.main.modules.users.services.CreateUserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/main/users")
@RequiredArgsConstructor
public class UserController {

    private final CreateUserService createUserService;

    @PostMapping
    public ResponseEntity<Object> createUser(@RequestBody @Valid UserRequestDTO request) {
        UserResponseDTO response = createUserService.execute(request);
        return HttpResponse.send("User created successfully", HttpStatus.CREATED, response);
    }
}
