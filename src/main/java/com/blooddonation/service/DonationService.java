package com.blooddonation.service;

import com.blooddonation.entity.Donation;
import com.blooddonation.entity.Donor;
import com.blooddonation.repository.DonationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class DonationService {
    @Autowired
    private DonationRepository donationRepository;

    @Autowired
    private DonorService donorService;

    @Autowired
    private BloodBankService bloodBankService;

    public List<Donation> getAllDonations() {
        return donationRepository.findAll();
    }

    public Donation saveDonation(Donation donation) {
        Donation saved = donationRepository.save(donation);
        if (donation.getDonor() != null) {
            Donor donor = donation.getDonor();
            donor.setLastDonationDate(donation.getDonationDate());
            donorService.saveDonor(donor);
            donorService.updateEligibility(donor.getId());
        }
        if (donation.getBloodGroup() != null) {
            bloodBankService.updateBloodUnits(donation.getBloodGroup(), donation.getUnitsDonated());
        }
        return saved;
    }

    public void deleteDonation(Long id) {
        donationRepository.deleteById(id);
    }

    public List<Donation> getDonationsByDonor(Long donorId) {
        return donationRepository.findByDonorId(donorId);
    }
}
