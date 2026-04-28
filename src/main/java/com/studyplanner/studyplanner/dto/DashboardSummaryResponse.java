package com.studyplanner.studyplanner.dto;

public class DashboardSummaryResponse {

    private Long totalAssignments;
    private Long pendingAssignments;
    private Long inProgressAssignments;
    private Long completedAssignments;
    private Long totalSubjects;
    private String nearestDeadlineTitle;

    public DashboardSummaryResponse(
            Long totalAssignments,
            Long pendingAssignments,
            Long inProgressAssignments,
            Long completedAssignments,
            Long totalSubjects,
            String nearestDeadlineTitle
    ) {
        this.totalAssignments = totalAssignments;
        this.pendingAssignments = pendingAssignments;
        this.inProgressAssignments = inProgressAssignments;
        this.completedAssignments = completedAssignments;
        this.totalSubjects = totalSubjects;
        this.nearestDeadlineTitle = nearestDeadlineTitle;
    }

    public Long getTotalAssignments() {
        return totalAssignments;
    }

    public Long getPendingAssignments() {
        return pendingAssignments;
    }

    public Long getInProgressAssignments() {
        return inProgressAssignments;
    }

    public Long getCompletedAssignments() {
        return completedAssignments;
    }

    public Long getTotalSubjects() {
        return totalSubjects;
    }

    public String getNearestDeadlineTitle() {
        return nearestDeadlineTitle;
    }
}