package com.vandana.placement.controller;

import com.vandana.placement.entity.Student;
import com.vandana.placement.service.PlacementService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {
    private final PlacementService service;
    public StudentController(PlacementService service) { this.service = service; }

    @GetMapping
    public List<Student> all() { return service.getStudents(); }

    @GetMapping("/{id}")
    public Student one(@PathVariable Long id) { return service.getStudent(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student create(@Valid @RequestBody Student student) { return service.addStudent(student); }

    @GetMapping("/{id}/eligible-jobs")
    public List<?> eligibleJobs(@PathVariable Long id) { return service.getEligibleJobs(id); }

    @GetMapping("/{id}/applications")
    public List<?> applications(@PathVariable Long id) { return service.getApplicationsForStudent(id); }
}
