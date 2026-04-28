package com.studyplanner.studyplanner.controllers;

import com.studyplanner.studyplanner.models.Assignment;
import com.studyplanner.studyplanner.services.AssignmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@CrossOrigin
public class AssignmentController {

    private final AssignmentService service;

    public AssignmentController(AssignmentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Assignment> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Assignment getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Assignment create(@RequestBody Assignment assignment) {
        return service.create(assignment);
    }

    @PutMapping("/{id}")
    public Assignment update(@PathVariable Long id, @RequestBody Assignment assignment) {
        return service.update(id, assignment);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.delete(id);
    }
}