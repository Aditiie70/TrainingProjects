package com.example.mvcdemo1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class MyController {

	@GetMapping("/")
	public String index() {
		return "index.jsp";
	}
	
	@RequestMapping("/register")
	public String register(@RequestParam String fname,@RequestParam String lname) {
		System.err.println(fname);  //printing in server console
		System.err.println(lname);//printing in server console
		return "success.jsp";
	}

}
