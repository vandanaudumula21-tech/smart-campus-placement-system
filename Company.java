package com.vandana.placement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "companies")
public class Company {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String companyName;

    @NotBlank
    @Column(nullable = false)
    private String industry;

    @Email
    @NotBlank
    @Column(nullable = false)
    private String contactEmail;

    private String website;

    public Company() {}

    public Long getId() { return id; }
    public String getCompanyName() { return companyName; }
    public String getIndustry() { return industry; }
    public String getContactEmail() { return contactEmail; }
    public String getWebsite() { return website; }

    public void setId(Long id) { this.id = id; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }
    public void setIndustry(String industry) { this.industry = industry; }
    public void setContactEmail(String contactEmail) { this.contactEmail = contactEmail; }
    public void setWebsite(String website) { this.website = website; }
}
