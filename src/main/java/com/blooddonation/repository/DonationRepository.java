package com.blooddonation.repository;

import com.blooddonation.entity.Donation;
import com.blooddonation.entity.BloodGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface DonationRepository extends JpaRepository<Donation, Long> {
    List<Donation> findByDonorId(Long donorId);
    List<Donation> findByBloodGroup(BloodGroup bloodGroup);
    List<Donation> findByDonationDateBetween(LocalDate startDate, LocalDate endDate);
}
