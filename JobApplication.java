package com.vandana.placement.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "job_applications",
       uniqueConstraints = @UniqueConstraint(columnNames = {"student_id", "job_id"}))
public class JobApplication {
    public enum Status { APPLIED, UNDER_REVIEW, SHORTLISTED, REJECTED, SELECTED }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "student_id")
    private Student student;

    @ManyToOne(optional = false)
    @JoinColumn(name = "job_id")
    private Job job;

    @Column(nullable = false)
    private LocalDate appliedDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    public JobApplication() {}

    public JobApplication(Student student, Job job) {
        this.student = student;
        this.job = job;
        this.appliedDate = LocalDate.now();
        this.status = Status.APPLIED;
    }

    public Long getId() { return id; }
    public Student getStudent() { return student; }
    public Job getJob() { return job; }
    public LocalDate getAppliedDate() { return appliedDate; }
    public Status getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setStudent(Student student) { this.student = student; }
    public void setJob(Job job) { this.job = job; }
    public void setAppliedDate(LocalDate appliedDate) { this.appliedDate = appliedDate; }
    public void setStatus(Status status) { this.status = status; }
}
