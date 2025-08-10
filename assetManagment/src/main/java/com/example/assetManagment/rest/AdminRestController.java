package com.example.assetManagment.rest;

import com.example.assetManagment.entity.Admin;
import com.example.assetManagment.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminRestController {

    @Autowired
    private AdminRepository adminRepo;

    @PostMapping
    public ResponseEntity<Admin> insertAdmin(@RequestBody Admin admin) {
        adminRepo.save(admin);
        return new ResponseEntity<>(admin, HttpStatus.CREATED);
    }

   
    @GetMapping
    public ResponseEntity<List<Admin>> getAllAdmins() {
        List<Admin> admins = adminRepo.findAll();
        return new ResponseEntity<>(admins, HttpStatus.OK);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<Admin> getAdminById(@PathVariable int id) {
        return adminRepo.findById(id)
                .map(admin -> new ResponseEntity<>(admin, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<Admin> updateAdmin(@PathVariable int id, @RequestBody Admin updatedAdmin) {
        return adminRepo.findById(id).map(admin -> {
            admin.setName(updatedAdmin.getName());
            admin.setEmail(updatedAdmin.getEmail());
            admin.setPassword(updatedAdmin.getPassword());
            adminRepo.save(admin);
            return ResponseEntity.ok(admin);
        }).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(null));
    }

  
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAdmin(@PathVariable int id) {
        if (adminRepo.existsById(id)) {
            adminRepo.deleteById(id);
            return ResponseEntity.ok("Admin deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Admin not found");
        }
    }
}
