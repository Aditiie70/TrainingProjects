package com.example.assetManagment.controller;

import com.example.assetManagment.entity.Admin;
import com.example.assetManagment.entity.Asset;
import com.example.assetManagment.service.AdminService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    
    @GetMapping("/login")
    public String showLogin(Model model) {
        model.addAttribute("admin", new Admin());
        return "forward:/adminLogin.jsp";  
    }

    
    @PostMapping("/login")
    public String login(@ModelAttribute Admin admin, HttpSession session, Model model) {
        Admin existing = adminService.login(admin.getEmail(), admin.getPassword());
        if (existing != null) {
            session.setAttribute("adminId", existing.getId());
            session.setAttribute("role", "ROLE_ADMIN"); // Add this
            return "redirect:/admin/dashboard";
        } else {
            model.addAttribute("error", "Invalid email or password");
            return "forward:/adminLogin.jsp";
        }
    }


    
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        if (session.getAttribute("adminId") == null || !"ROLE_ADMIN".equals(session.getAttribute("role"))) {
            return "redirect:/admin/login";
        }

        model.addAttribute("assets", adminService.getAllAssets());
        model.addAttribute("assetRequests", adminService.getAllAssetRequests());
        model.addAttribute("serviceRequests", adminService.getAllServiceRequests());

        return "forward:/adminDashboard.jsp";
    }


    
    @GetMapping("/addAsset")
    public String showAssetForm(Model model) {
        model.addAttribute("asset", new Asset());
        return "forward:/assetForm.jsp";
    }

   
    @PostMapping("/addAsset")
    public String addAsset(@ModelAttribute Asset asset) {
        adminService.saveAsset(asset);
        return "redirect:/admin/dashboard";
    }

    
    @PostMapping("/assignAsset")
    public String assignAsset(@RequestParam int assetId, @RequestParam int employeeId) {
        adminService.assignAsset(assetId, employeeId);
        return "redirect:/admin/dashboard";
    }

    
    @PostMapping("/updateServiceStatus")
    public String updateServiceStatus(@RequestParam int id, @RequestParam String status) {
        adminService.updateServiceStatus(id, status);
        return "redirect:/admin/dashboard";
    }

    
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/admin/login";
    }
}
