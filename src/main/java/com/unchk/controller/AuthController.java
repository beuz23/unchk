package com.unchk.controller;

import com.unchk.dto.LoginResponse;
import com.unchk.service.AuthService;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    private final AuthService authService;

    public AuthController(
            AuthService authService
    ) {

        this.authService = authService;

    }

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody Map<String, String> request
    ) {

        String email =
                request.get("email");

        String password =
                request.get("password");

        return authService.login(
                email,
                password
        );

    }

}