package com.example.demoproject1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demoproject1.Repo.EmpRepo;
import com.example.demoproject1.entity.Emp;

@Controller
public class EmpController {
	
	@Autowired
	private EmpRepo empRepository;
	
	
	 @GetMapping("/login")
	    public String showLoginPage(Model model) {
	        model.addAttribute("emp", new Emp());
	        return "login.jsp";
	    }
	
	 @PostMapping("/login")
	    public String handleLogin(@ModelAttribute Emp emp, Model model) {
	        empRepository.save(emp);  
	        model.addAttribute("emp", emp);
	        return "emp.jsp"; 
	    }

    
	

}
