package com.example.assetManagment.rest;

import com.example.assetManagment.entity.Asset;
import com.example.assetManagment.repository.AssetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/asset")
public class AssetRestController {

    @Autowired
    private AssetRepository assetRepo;

    @GetMapping
    public ResponseEntity<List<Asset>> getAllAssets() {
        return ResponseEntity.ok(assetRepo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Asset> getAssetById(@PathVariable int id) {
        return assetRepo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(null));
    }

    
    @PostMapping
    public ResponseEntity<Asset> createAsset(@RequestBody Asset asset) {
        Asset saved = assetRepo.save(asset);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<Asset> updateAsset(@PathVariable int id, @RequestBody Asset updatedAsset) {
        return assetRepo.findById(id).map(asset -> {
            asset.setAssetNo(updatedAsset.getAssetNo());
            asset.setAssetName(updatedAsset.getAssetName());
            asset.setCategory(updatedAsset.getCategory());
            asset.setStatus(updatedAsset.getStatus());
            asset.setAssignedTo(updatedAsset.getAssignedTo());
            assetRepo.save(asset);
            return ResponseEntity.ok(asset);
        }).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(null));
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAsset(@PathVariable int id) {
        if (assetRepo.existsById(id)) {
            assetRepo.deleteById(id);
            return ResponseEntity.ok("Asset deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Asset not found");
        }
    }
}
