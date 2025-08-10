package com.example.assetManagment.controller;

import com.example.assetManagment.entity.*;
import com.example.assetManagment.service.EmployeeService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "forward:/register.jsp";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute Employee employee) {
        employeeService.register(employee);
        return "redirect:/employee/login";
    }

    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "forward:/login.jsp";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute Employee employee, HttpSession session, Model model) {
        Employee existing = employeeService.login(employee.getEmail(), employee.getPassword());
        if (existing != null) {
            session.setAttribute("employeeId", existing.getId());
            session.setAttribute("role", "ROLE_EMPLOYEE"); // Add this
            return "redirect:/employee/dashboard";
        } else {
            model.addAttribute("error", "Invalid credentials!");
            return "forward:/login.jsp";
        }
    }


    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Integer empId = (Integer) session.getAttribute("employeeId");
        String role = (String) session.getAttribute("role");
        if (empId == null || !"ROLE_EMPLOYEE".equals(role)) {
            return "redirect:/employee/login";
        }

        model.addAttribute("employee", employeeService.getById(empId));
        model.addAttribute("assets", employeeService.getAssignedAssets(empId));
        model.addAttribute("assetRequests", employeeService.getAssetRequests(empId));
        model.addAttribute("serviceRequests", employeeService.getServiceRequests(empId));

        return "forward:/dashboard.jsp";
    }


    @GetMapping("/requestAsset")
    public String showAssetRequestForm(Model model) {
        model.addAttribute("request", new AssetRequest());
        return "forward:/requestAsset.jsp";
    }

    @PostMapping("/requestAsset")
    public String requestAsset(@ModelAttribute AssetRequest request, HttpSession session) {
        Integer empId = (Integer) session.getAttribute("employeeId");
        employeeService.submitAssetRequest(request, empId);
        return "redirect:/employee/dashboard";
    }

    @GetMapping("/serviceRequest")
    public String showServiceRequestForm(Model model) {
        model.addAttribute("service", new ServiceRequest());
        return "forward:/serviceRequest.jsp";
    }

    @PostMapping("/serviceRequest")
    public String submitServiceRequest(@ModelAttribute ServiceRequest request, HttpSession session) {
        Integer empId = (Integer) session.getAttribute("employeeId");
        employeeService.submitServiceRequest(request, empId);
        return "redirect:/employee/dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/employee/login";
    }
}
