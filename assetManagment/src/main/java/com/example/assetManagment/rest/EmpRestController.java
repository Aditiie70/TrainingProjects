package com.example.assetManagment.rest;

import com.example.assetManagment.entity.Employee;
import com.example.assetManagment.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
public class EmpRestController {

    @Autowired
    private EmployeeRepository employeeRepo;

    
    @PostMapping
    public ResponseEntity<Employee> insertEmployee(@RequestBody Employee employee) {
        employeeRepo.save(employee);
        return new ResponseEntity<Employee>(employee,HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
    	List<Employee> l1=employeeRepo.findAll();
        return new ResponseEntity<List<Employee>>(l1,HttpStatus.OK);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<List<Employee>> getEmployeeById(@PathVariable int id) {
        employeeRepo.findById(id);
        List<Employee> l1=employeeRepo.findAll();
        return new ResponseEntity<List<Employee>>(l1,HttpStatus.OK);
    }


    
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable int id, @RequestBody Employee updatedEmp) {
        return employeeRepo.findById(id).map(emp -> {
            emp.setName(updatedEmp.getName());
            emp.setEmail(updatedEmp.getEmail());
            emp.setPassword(updatedEmp.getPassword());
            employeeRepo.save(emp);
            return ResponseEntity.ok(emp);
        }).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(null));
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int id) {
        if (employeeRepo.existsById(id)) {
            employeeRepo.deleteById(id);
            return ResponseEntity.ok("Employee deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Employee not found");
        }
    }
}
