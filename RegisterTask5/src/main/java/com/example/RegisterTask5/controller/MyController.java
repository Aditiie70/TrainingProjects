package com.example.RegisterTask5.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.RegisterTask5.entity.Registration;
import com.example.RegisterTask5.repo.RegistrationRepository;

@Controller
public class MyController {
	
	@Autowired
    private RegistrationRepository registrationRepo;
	
	@GetMapping("/")
    public String showHome() {
        return "index";  
    }


	@PostMapping("/register")
	public String registerUser(@ModelAttribute Registration registration) {
	    registrationRepo.save(registration);
	    return "index";
	}

    
    @GetMapping("/register")
    public String showRegisterPage() {
        return "register.jsp";
    }
	
	
}
