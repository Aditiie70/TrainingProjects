package com.example.assetManagment.service;

import com.example.assetManagment.entity.*;
import com.example.assetManagment.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepo;

    @Autowired
    private AssetRepository assetRepo;

    @Autowired
    private ServiceRequestRepository serviceRequestRepo;

    @Autowired
    private AssetRequestRepository assetRequestRepo;

    public void register(Employee employee) {
        employeeRepo.save(employee);
    }

    public Employee login(String email, String password) {
        return employeeRepo.findByEmailAndPassword(email, password);
    }

    public Employee getById(int id) {
        return employeeRepo.findById(id).orElse(null);
    }

    public List<Asset> getAssignedAssets(int empId) {
        return assetRepo.findByAssignedTo(empId);
    }

    public List<AssetRequest> getAssetRequests(int empId) {
        return assetRequestRepo.findByEmployeeId(empId);
    }

    public List<ServiceRequest> getServiceRequests(int empId) {
        return serviceRequestRepo.findByEmployeeId(empId);
    }

    public void submitAssetRequest(AssetRequest request, int empId) {
        request.setEmployeeId(empId);
        request.setStatus("Pending");
        request.setRequestDate(new Timestamp(System.currentTimeMillis()));
        assetRequestRepo.save(request);
    }

    public void submitServiceRequest(ServiceRequest request, int empId) {
        request.setEmployeeId(empId);
        request.setStatus("Pending");
        serviceRequestRepo.save(request);
    }
}
