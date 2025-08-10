package com.example.springsecuritydemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

    @GetMapping("/home")
    public String home() {
        return "Welcome to Home Page (public)";
    }

    @GetMapping("/admin")
    public String admin() {
        return "Welcome to Admin Page (secured)";
    }
}
