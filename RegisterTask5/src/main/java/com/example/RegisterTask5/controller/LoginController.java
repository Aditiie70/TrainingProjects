package com.example.RegisterTask5.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.RegisterTask5.entity.Registration;
import com.example.RegisterTask5.repo.RegistrationRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    @Autowired
    private RegistrationRepository empRepo;


    @PostMapping("/employeeAuthenticate")
    public String authenticateEmployee(@RequestParam String email, @RequestParam String password, Model model) {
        Registration employee = empRepo.findByEmail(email);
        if (employee != null && employee.getPassword().equals(password)) {
            model.addAttribute("employee", employee);
            return "employeeDashboard";
        } else {
            model.addAttribute("error", "Invalid Email or Password");
            return "employeeLogin.jsp";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "login.jsp";
    }
}