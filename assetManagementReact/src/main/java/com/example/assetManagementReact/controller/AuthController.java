package com.example.assetManagementReact.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.assetManagementReact.entity.User;
import com.example.assetManagementReact.service.UserService;
import com.example.assetManagementReact.security.JwtUtil; // ✅ Import your JWT utility

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000/")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;  //Inject JwtUtil class

    //Register a new user
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody User user) {
        User saved = userService.register(user);
        return ResponseEntity.ok(saved);
    }

    //Login an existing user and return token
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        User found = userService.login(user.getEmail(), user.getPassword());

        if (found != null) {
            String token = jwtUtil.generateToken(found.getEmail()); // ✅ Generate token
            return ResponseEntity.ok(new LoginResponse(found.getEmail(), found.getRole(), token));
        } else {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }

    //Updated inner response class with token field
    static class LoginResponse {
        private String email;
        private String role;
        private String token;

        public LoginResponse(String email, String role, String token) {
            this.email = email;
            this.role = role;
            this.token = token;
        }

        public String getEmail() {
            return email;
        }

        public String getRole() {
            return role;
        }

        public String getToken() {
            return token;
        }
    }
}
