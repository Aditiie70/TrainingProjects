package com.example.demoRest1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demoRest1.entity.Student;
import com.example.demoRest1.repo.StudentRepo;

@RestController
public class Mycontroller {
	
	@Autowired
	StudentRepo repo;
	
	@PostMapping("/api/student")
	public ResponseEntity<Student> insertStudent(@RequestBody Student student){
		repo.save(student);
		return new ResponseEntity<Student>(student, HttpStatus.OK);
	}
}
