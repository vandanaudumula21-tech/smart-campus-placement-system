package com.vandana.placement.controller;

import com.vandana.placement.entity.Company;
import com.vandana.placement.entity.Job;
import com.vandana.placement.service.PlacementService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/companies")
@CrossOrigin(origins = "*")
public class CompanyController {
    private final PlacementService service;
    public CompanyController(PlacementService service) { this.service = service; }

    @GetMapping
    public List<Company> all() { return service.getCompanies(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Company create(@Valid @RequestBody Company company) { return service.addCompany(company); }

    @PostMapping("/{companyId}/jobs")
    @ResponseStatus(HttpStatus.CREATED)
    public Job postJob(@PathVariable Long companyId, @Valid @RequestBody Job job) {
        return service.postJob(companyId, job);
    }

    @GetMapping("/{companyId}/jobs")
    public List<Job> jobs(@PathVariable Long companyId) { return service.getJobsByCompany(companyId); }
}
