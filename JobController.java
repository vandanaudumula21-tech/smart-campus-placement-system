package com.vandana.placement.controller;

import com.vandana.placement.entity.Job;
import com.vandana.placement.entity.JobApplication;
import com.vandana.placement.service.PlacementService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class JobController {
    private final PlacementService service;
    public JobController(PlacementService service) { this.service = service; }

    @GetMapping("/jobs")
    public List<Job> allJobs() { return service.getJobs(); }

    @GetMapping("/jobs/{jobId}")
    public Job oneJob(@PathVariable Long jobId) { return service.getJob(jobId); }

    @PostMapping("/jobs/{jobId}/apply")
    @ResponseStatus(HttpStatus.CREATED)
    public JobApplication apply(@PathVariable Long jobId, @RequestBody Map<String, Long> body) {
        Long studentId = body.get("studentId");
        if (studentId == null) {
            throw new com.vandana.placement.exception.BadRequestException("studentId is required.");
        }
        return service.apply(studentId, jobId);
    }

    @GetMapping("/jobs/{jobId}/applications")
    public List<JobApplication> applications(@PathVariable Long jobId) {
        return service.getApplicationsForJob(jobId);
    }

    @PatchMapping("/applications/{applicationId}/status")
    public JobApplication updateStatus(@PathVariable Long applicationId,
                                       @RequestBody Map<String, String> body) {
        String value = body.get("status");
        if (value == null) {
            throw new com.vandana.placement.exception.BadRequestException("status is required.");
        }
        try {
            return service.updateApplicationStatus(applicationId,
                    JobApplication.Status.valueOf(value.toUpperCase()));
        } catch (IllegalArgumentException ex) {
            throw new com.vandana.placement.exception.BadRequestException(
                    "Invalid status. Use APPLIED, UNDER_REVIEW, SHORTLISTED, REJECTED, or SELECTED.");
        }
    }
}
