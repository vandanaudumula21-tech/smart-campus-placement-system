package com.vandana.placement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false)
    private String fullName;

    @Email
    @NotBlank
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank
    @Column(nullable = false)
    private String department;

    @NotNull
    @Min(0)
    @Column(nullable = false)
    private Double cgpa;

    @NotBlank
    @Column(nullable = false, length = 1000)
    private String skills;

    private String graduationYear;
    private String resumeUrl;

    public Student() {}

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getDepartment() { return department; }
    public Double getCgpa() { return cgpa; }
    public String getSkills() { return skills; }
    public String getGraduationYear() { return graduationYear; }
    public String getResumeUrl() { return resumeUrl; }

    public void setId(Long id) { this.id = id; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setEmail(String email) { this.email = email; }
    public void setDepartment(String department) { this.department = department; }
    public void setCgpa(Double cgpa) { this.cgpa = cgpa; }
    public void setSkills(String skills) { this.skills = skills; }
    public void setGraduationYear(String graduationYear) { this.graduationYear = graduationYear; }
    public void setResumeUrl(String resumeUrl) { this.resumeUrl = resumeUrl; }
}
