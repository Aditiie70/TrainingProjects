package com.example.RegisterTask5.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.RegisterTask5.entity.Admin;
import com.example.RegisterTask5.repo.AdminRepository;
import jakarta.servlet.http.HttpSession;

@Controller
public class AdminController {

    @Autowired
    private AdminRepository adminRepo;

    @GetMapping("/adminLogin")
    public String showAdminLoginPage() {
        return "adminLogin.jsp";
    }

    @PostMapping("/adminAuthenticate")
    public String authenticateAdmin(@RequestParam String email, @RequestParam String password, Model model, HttpSession session) {
        Admin admin = adminRepo.findByEmail(email);
        if (admin != null && admin.getPassword().equals(password)) {
            session.setAttribute("adminEmail", admin.getEmail());
            return "adminDashboard";
        } else {
            model.addAttribute("error", "Invalid Email or Password");
            return "adminLogin";
        }
    }

}