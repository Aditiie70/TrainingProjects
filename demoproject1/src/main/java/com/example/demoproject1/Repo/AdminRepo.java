package com.example.demoproject1.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demoproject1.entity.Admin;

public interface AdminRepo extends JpaRepository<Admin, Integer> {

}
