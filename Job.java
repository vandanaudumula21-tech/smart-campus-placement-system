package com.vandana.placement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "jobs")
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String jobTitle;

    @NotBlank
    @Column(nullable = false, length = 2000)
    private String description;

    @NotBlank
    @Column(nullable = false)
    private String requiredSkills;

    @NotNull
    @Min(0)
    @Column(nullable = false)
    private Double minimumCgpa;

    @NotBlank
    @Column(nullable = false)
    private String location;

    private LocalDate deadline;

    @ManyToOne(optional = false)
    @JoinColumn(name = "company_id")
    private Company company;

    public Job() {}

    public Long getId() { return id; }
    public String getJobTitle() { return jobTitle; }
    public String getDescription() { return description; }
    public String getRequiredSkills() { return requiredSkills; }
    public Double getMinimumCgpa() { return minimumCgpa; }
    public String getLocation() { return location; }
    public LocalDate getDeadline() { return deadline; }
    public Company getCompany() { return company; }

    public void setId(Long id) { this.id = id; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public void setDescription(String description) { this.description = description; }
    public void setRequiredSkills(String requiredSkills) { this.requiredSkills = requiredSkills; }
    public void setMinimumCgpa(Double minimumCgpa) { this.minimumCgpa = minimumCgpa; }
    public void setLocation(String location) { this.location = location; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
    public void setCompany(Company company) { this.company = company; }
}
