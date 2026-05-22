package com.blooddonation.repository;

import com.blooddonation.entity.BloodBank;
import com.blooddonation.entity.BloodGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface BloodBankRepository extends JpaRepository<BloodBank, Long> {
    Optional<BloodBank> findByBloodGroup(BloodGroup bloodGroup);
}
