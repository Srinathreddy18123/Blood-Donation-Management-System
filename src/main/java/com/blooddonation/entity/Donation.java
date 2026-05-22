package com.blooddonation.entity;
import jakarta.validation.constraints.Size;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "donations")
public class Donation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "donor_id")
    private Donor donor;

    @Enumerated(EnumType.STRING)
    private BloodGroup bloodGroup;

    private int unitsDonated;

    private LocalDate donationDate;

    @Size(max = 500)
    private String notes;

    public Donation() {}

    public Donation(Donor donor, BloodGroup bloodGroup, int unitsDonated, LocalDate donationDate, String notes) {
        this.donor = donor;
        this.bloodGroup = bloodGroup;
        this.unitsDonated = unitsDonated;
        this.donationDate = donationDate;
        this.notes = notes;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Donor getDonor() { return donor; }
    public void setDonor(Donor donor) { this.donor = donor; }

    public BloodGroup getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(BloodGroup bloodGroup) { this.bloodGroup = bloodGroup; }

    public int getUnitsDonated() { return unitsDonated; }
    public void setUnitsDonated(int unitsDonated) { this.unitsDonated = unitsDonated; }

    public LocalDate getDonationDate() { return donationDate; }
    public void setDonationDate(LocalDate donationDate) { this.donationDate = donationDate; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
