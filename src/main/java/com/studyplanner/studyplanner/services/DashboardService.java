package com.studyplanner.studyplanner.services;

import com.studyplanner.studyplanner.dto.DashboardSummaryResponse;
import com.studyplanner.studyplanner.models.Assignment;
import com.studyplanner.studyplanner.models.Subject;
import com.studyplanner.studyplanner.repositories.AssignmentRepository;
import com.studyplanner.studyplanner.repositories.SubjectRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class DashboardService {

    private final AssignmentRepository assignmentRepository;
    private final SubjectRepository subjectRepository;

    public DashboardService(AssignmentRepository assignmentRepository, SubjectRepository subjectRepository) {
        this.assignmentRepository = assignmentRepository;
        this.subjectRepository = subjectRepository;
    }

    public DashboardSummaryResponse getSummary(Long userId) {
        List<Assignment> assignments = assignmentRepository.findByUserId(userId);
        List<Subject> subjects = subjectRepository.findByUserId(userId);

        Long totalAssignments = (long) assignments.size();

        Long pending = assignments.stream()
                .filter(a -> "pending".equalsIgnoreCase(a.getStatus()))
                .count();

        Long inProgress = assignments.stream()
                .filter(a -> "in_progress".equalsIgnoreCase(a.getStatus()))
                .count();

        Long completed = assignments.stream()
                .filter(a -> "completed".equalsIgnoreCase(a.getStatus()) || "done".equalsIgnoreCase(a.getStatus()))
                .count();

        String nearestDeadlineTitle = assignments.stream()
                .filter(a -> a.getDeadline() != null)
                .min(Comparator.comparing(Assignment::getDeadline))
                .map(Assignment::getTitle)
                .orElse("Belum ada deadline");

        return new DashboardSummaryResponse(
                totalAssignments,
                pending,
                inProgress,
                completed,
                (long) subjects.size(),
                nearestDeadlineTitle
        );
    }
}