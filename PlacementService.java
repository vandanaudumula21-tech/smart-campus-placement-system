package com.vandana.placement.service;

import com.vandana.placement.entity.*;
import com.vandana.placement.exception.*;
import com.vandana.placement.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;

@Service
public class PlacementService {
    private final StudentRepository students;
    private final CompanyRepository companies;
    private final JobRepository jobs;
    private final JobApplicationRepository applications;

    public PlacementService(StudentRepository students, CompanyRepository companies,
                            JobRepository jobs, JobApplicationRepository applications) {
        this.students = students;
        this.companies = companies;
        this.jobs = jobs;
        this.applications = applications;
    }

    public List<Student> getStudents() { return students.findAll(); }
    public Student getStudent(Long id) {
        return students.findById(id).orElseThrow(() -> new NotFoundException("Student not found: " + id));
    }
    public Student addStudent(Student student) { return students.save(student); }

    public List<Company> getCompanies() { return companies.findAll(); }
    public Company addCompany(Company company) { return companies.save(company); }
    private Company getCompany(Long id) {
        return companies.findById(id).orElseThrow(() -> new NotFoundException("Company not found: " + id));
    }

    public List<Job> getJobs() { return jobs.findAll(); }
    public Job getJob(Long id) {
        return jobs.findById(id).orElseThrow(() -> new NotFoundException("Job not found: " + id));
    }

    public Job postJob(Long companyId, Job job) {
        job.setCompany(getCompany(companyId));
        return jobs.save(job);
    }

    public List<Job> getJobsByCompany(Long companyId) {
        getCompany(companyId);
        return jobs.findByCompanyId(companyId);
    }

    public List<Job> getEligibleJobs(Long studentId) {
        Student student = getStudent(studentId);
        return jobs.findAll().stream()
                .filter(job -> job.getDeadline() == null || !job.getDeadline().isBefore(LocalDate.now()))
                .filter(job -> student.getCgpa() >= job.getMinimumCgpa())
                .filter(job -> hasMatchingSkill(student.getSkills(), job.getRequiredSkills()))
                .toList();
    }

    private boolean hasMatchingSkill(String studentSkills, String requiredSkills) {
        String studentText = studentSkills.toLowerCase(Locale.ROOT);
        for (String skill : requiredSkills.split(",")) {
            String cleaned = skill.trim().toLowerCase(Locale.ROOT);
            if (!cleaned.isEmpty() && studentText.contains(cleaned)) return true;
        }
        return false;
    }

    @Transactional
    public JobApplication apply(Long studentId, Long jobId) {
        Student student = getStudent(studentId);
        Job job = getJob(jobId);
        if (job.getDeadline() != null && job.getDeadline().isBefore(LocalDate.now())) {
            throw new BadRequestException("The application deadline has passed.");
        }
        if (student.getCgpa() < job.getMinimumCgpa()) {
            throw new BadRequestException("You do not meet the minimum CGPA requirement.");
        }
        if (applications.existsByStudentIdAndJobId(studentId, jobId)) {
            throw new BadRequestException("You have already applied for this job.");
        }
        return applications.save(new JobApplication(student, job));
    }

    public List<JobApplication> getApplicationsForStudent(Long studentId) {
        getStudent(studentId);
        return applications.findByStudentId(studentId);
    }

    public List<JobApplication> getApplicationsForJob(Long jobId) {
        getJob(jobId);
        return applications.findByJobId(jobId);
    }

    public JobApplication updateApplicationStatus(Long applicationId, JobApplication.Status status) {
        JobApplication application = applications.findById(applicationId)
                .orElseThrow(() -> new NotFoundException("Application not found: " + applicationId));
        application.setStatus(status);
        return applications.save(application);
    }
}
