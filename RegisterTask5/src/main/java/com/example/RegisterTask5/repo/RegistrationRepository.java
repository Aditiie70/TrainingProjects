package com.example.RegisterTask5.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.RegisterTask5.entity.Registration;

public interface RegistrationRepository extends JpaRepository<Registration, String> {

	Registration findByEmail(String email);

}
