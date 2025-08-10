package com.example.demoproject1.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demoproject1.entity.Emp;

public interface EmpRepo extends JpaRepository<Emp, Integer>{

}
