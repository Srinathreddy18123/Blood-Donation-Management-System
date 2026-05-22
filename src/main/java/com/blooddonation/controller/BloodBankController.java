package com.blooddonation.controller;

import com.blooddonation.entity.BloodBank;
import org.springframework.web.bind.annotation.CrossOrigin;
import com.blooddonation.entity.BloodGroup;
import com.blooddonation.service.BloodBankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/blood-bank")
@CrossOrigin(origins = "*")
public class BloodBankController {
    @Autowired
    private BloodBankService bloodBankService;

    @GetMapping
    public List<BloodBank> getAllBloodBanks() {
        return bloodBankService.getAllBloodBanks();
    }

    @GetMapping("/{bloodGroup}")
    public ResponseEntity<BloodBank> getBloodBankByGroup(@PathVariable BloodGroup bloodGroup) {
        return bloodBankService.getBloodBankByGroup(bloodGroup)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{bloodGroup}/units")
    public ResponseEntity<Integer> getAvailableUnits(@PathVariable BloodGroup bloodGroup) {
        return ResponseEntity.ok(bloodBankService.getAvailableUnits(bloodGroup));
    }
}
