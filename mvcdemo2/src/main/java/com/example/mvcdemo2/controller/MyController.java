package com.example.mvcdemo2.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.mvcdemo2.entity.Register;
 
@Controller
public class MyController {
	@RequestMapping("/")
	public String index() {
		return "index.jsp";
	}
	
//	@RequestMapping("/register") //here no Register.java was created
//	public String register(@RequestParam String email,@RequestParam String password,@RequestParam String fullname,@RequestParam String phone,@RequestParam String address,@RequestParam String gender,Model model) {
//		System.err.println(email);
//		System.err.println(password);
//		System.err.println(fullname);
//		System.err.println(phone);
//		System.err.println(address);
//		System.err.println(gender);
		
	@RequestMapping("/register")
	public String register(Register register,Model model) {
		System.err.println(register); // creating obj for Register class and passing it 
		
		
		model.addAttribute("r1", register); //this is written for passing the attributes(values) on web page(to success.jsp).
		return "success.jsp";
	}
}
 