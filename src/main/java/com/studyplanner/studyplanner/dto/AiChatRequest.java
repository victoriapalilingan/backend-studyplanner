package com.studyplanner.studyplanner.dto;

public class AiChatRequest {

    private Long userId;
    private String question;

    public Long getUserId() {
        return userId;
    }

    public String getQuestion() {
        return question;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setQuestion(String question) {
        this.question = question;
    }
}