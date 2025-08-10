package com.example.demoRest1.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demoRest1.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Long> 
 {

}
