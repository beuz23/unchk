package com.unchk.service;

import com.unchk.dto.LoginResponse;
import com.unchk.models.User;
import com.unchk.repository.UserRepository;

import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(
            UserRepository userRepository
    ) {

        this.userRepository =
                userRepository;

    }

    public LoginResponse login(
            String email,
            String password
    ) {

        User user =
                userRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Utilisateur introuvable"
                                )
                        );

        if (
                !password.equals(
                        user.getPassword()
                )
        ) {

            throw new RuntimeException(
                    "Mot de passe incorrect"
            );
        }

        return new LoginResponse(

                "demo-token",

                user.getRole()

        );
    }
}