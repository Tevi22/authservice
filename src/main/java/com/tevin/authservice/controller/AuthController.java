package com.tevin.authservice.controller;

import com.tevin.authservice.model.User;
import com.tevin.authservice.service.UserService;
import jakarta.xml.bind.JAXBException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for authentication and registration.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Authenticates a user using username and password.
     */
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user) throws JAXBException {
        boolean valid = userService.authenticate(user.getUsername(), user.getPassword());

        if (valid) {
            return ResponseEntity.ok("Authentication successful");
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Invalid username or password");
    }

    /**
     * Registers a new user and stores them in XML.
     */
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user) throws JAXBException {
        boolean registered = userService.register(user);

        if (registered) {
            return ResponseEntity.ok("User registered successfully");
        }
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body("Username already exists");
    }
}
