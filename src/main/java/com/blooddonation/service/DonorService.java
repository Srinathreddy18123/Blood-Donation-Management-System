package com.blooddonation.service;

import com.blooddonation.entity.Donor;
import com.blooddonation.repository.DonorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class DonorService {
    @Autowired
    private DonorRepository donorRepository;

    public List<Donor> getAllDonors() {
        return donorRepository.findAll();
    }

    public Optional<Donor> getDonorById(Long id) {
        return donorRepository.findById(id);
    }

    public Donor saveDonor(Donor donor) {
        return donorRepository.save(donor);
    }

    public void deleteDonor(Long id) {
        donorRepository.deleteById(id);
    }

    public List<Donor> getDonorsByBloodGroup(String bloodGroup) {
        return donorRepository.findByBloodGroup(bloodGroup);
    }

    public List<Donor> getEligibleDonors() {
        return donorRepository.findByEligibleTrue();
    }

    public boolean isDonorEligible(Donor donor) {
        if (donor.getLastDonationDate() == null) return true;
        return donor.getLastDonationDate().plusMonths(3).isBefore(LocalDate.now());
    }

    public Donor updateEligibility(Long id) {
        Optional<Donor> donorOpt = donorRepository.findById(id);
        if (donorOpt.isPresent()) {
            Donor donor = donorOpt.get();
            donor.setEligible(isDonorEligible(donor));
            return donorRepository.save(donor);
        }
        return null;
    }
}
