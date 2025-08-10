package com.example.assetManagment.service;

import com.example.assetManagment.entity.*;
import com.example.assetManagment.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepo;

    @Autowired
    private AssetRepository assetRepo;

    @Autowired
    private ServiceRequestRepository serviceRequestRepo;

    @Autowired
    private AssetRequestRepository assetRequestRepo;

    public Admin login(String email, String password) {
        return adminRepo.findByEmailAndPassword(email, password);
    }

    public void saveAsset(Asset asset) {
        asset.setStatus("Available");
        assetRepo.save(asset);
    }

    public void assignAsset(int assetId, int employeeId) {
        Asset asset = assetRepo.findById(assetId).orElse(null);
        if (asset != null) {
            asset.setAssignedTo(employeeId);
            asset.setStatus("Assigned");
            assetRepo.save(asset);
        }
    }

    public void updateServiceStatus(int id, String status) {
        ServiceRequest req = serviceRequestRepo.findById(id).orElse(null);
        if (req != null) {
            req.setStatus(status);
            serviceRequestRepo.save(req);
        }
    }

    public List<Asset> getAllAssets() {
        return assetRepo.findAll();
    }

    public List<AssetRequest> getAllAssetRequests() {
        return assetRequestRepo.findAll();
    }

    public List<ServiceRequest> getAllServiceRequests() {
        return serviceRequestRepo.findAll();
    }
}
