package com.example.RegisterTask5.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.RegisterTask5.entity.Admin;

public interface AdminRepository extends JpaRepository<Admin, String> {

	Admin findByEmail(String email);

	Admin findByEmailAndPassword(String email, String password);

}
