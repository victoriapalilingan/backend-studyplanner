package com.studyplanner.studyplanner.services;

import com.studyplanner.studyplanner.models.Assignment;
import com.studyplanner.studyplanner.repositories.AssignmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssignmentService {

    private final AssignmentRepository repo;

    public AssignmentService(AssignmentRepository repo) {
        this.repo = repo;
    }

    public List<Assignment> getAll() {
        return repo.findAll();
    }

    public Assignment getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Assignment create(Assignment assignment) {
        return repo.save(assignment);
    }

    public Assignment update(Long id, Assignment newData) {
        Assignment assignment = repo.findById(id).orElse(null);

        if (assignment == null) {
            return null;
        }

        assignment.setUserId(newData.getUserId());
        assignment.setSubjectId(newData.getSubjectId());
        assignment.setTitle(newData.getTitle());
        assignment.setDescription(newData.getDescription());
        assignment.setDeadline(newData.getDeadline());
        assignment.setEstimatedHours(newData.getEstimatedHours());
        assignment.setStatus(newData.getStatus());

        return repo.save(assignment);
    }

    public String delete(Long id) {
        repo.deleteById(id);
        return "Assignment deleted";
    }
}