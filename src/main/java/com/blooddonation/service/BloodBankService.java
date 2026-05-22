package com.blooddonation.service;

import com.blooddonation.entity.BloodBank;
import com.blooddonation.entity.BloodGroup;
import com.blooddonation.repository.BloodBankRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BloodBankService {
    @Autowired
    private BloodBankRepository bloodBankRepository;

    public List<BloodBank> getAllBloodBanks() {
        return bloodBankRepository.findAll();
    }

    public Optional<BloodBank> getBloodBankByGroup(BloodGroup bloodGroup) {
        return bloodBankRepository.findByBloodGroup(bloodGroup);
    }

    public BloodBank updateBloodUnits(BloodGroup bloodGroup, int units) {
        Optional<BloodBank> bloodBankOpt = bloodBankRepository.findByBloodGroup(bloodGroup);
        BloodBank bloodBank;
        if (bloodBankOpt.isPresent()) {
            bloodBank = bloodBankOpt.get();
            bloodBank.setUnitsAvailable(bloodBank.getUnitsAvailable() + units);
        } else {
            bloodBank = new BloodBank(bloodGroup, units);
        }
        bloodBank.setLastUpdated(java.time.LocalDate.now());
        return bloodBankRepository.save(bloodBank);
    }

    public int getAvailableUnits(BloodGroup bloodGroup) {
        Optional<BloodBank> bloodBank = bloodBankRepository.findByBloodGroup(bloodGroup);
        return bloodBank.map(BloodBank::getUnitsAvailable).orElse(0);
    }
}
