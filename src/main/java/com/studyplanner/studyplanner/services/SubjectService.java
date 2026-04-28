package com.studyplanner.studyplanner.services;

import com.studyplanner.studyplanner.models.Subject;
import com.studyplanner.studyplanner.repositories.SubjectRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SubjectService {

    private final SubjectRepository repo;

    public SubjectService(SubjectRepository repo) {
        this.repo = repo;
    }

    public List<Subject> getAll() {
        return repo.findAll();
    }

    public Subject getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Subject create(Subject subject) {
        return repo.save(subject);
    }

    public Subject update(Long id, Subject newData) {
        Subject subject = repo.findById(id).orElse(null);

        if (subject == null) {
            return null;
        }

        subject.setName(newData.getName());
        subject.setUserId(newData.getUserId());
        subject.setUpdatedAt(LocalDateTime.now());

        return repo.save(subject);
    }

    public String delete(Long id) {
        repo.deleteById(id);
        return "Subject deleted";
    }
}