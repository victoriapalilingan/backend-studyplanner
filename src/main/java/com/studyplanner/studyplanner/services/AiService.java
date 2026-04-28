package com.studyplanner.studyplanner.services;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import com.studyplanner.studyplanner.dto.AiChatRequest;
import com.studyplanner.studyplanner.models.Assignment;
import com.studyplanner.studyplanner.models.Subject;
import com.studyplanner.studyplanner.repositories.AssignmentRepository;
import com.studyplanner.studyplanner.repositories.SubjectRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AiService {

    private final AssignmentRepository assignmentRepository;
    private final SubjectRepository subjectRepository;

    private String apiKey;

    public AiService(AssignmentRepository assignmentRepository, SubjectRepository subjectRepository) {
        this.assignmentRepository = assignmentRepository;
        this.subjectRepository = subjectRepository;
    }

    public Map<String, Object> chat(AiChatRequest request) {
        Map<String, Object> response = new HashMap<>();

        List<Assignment> assignments = assignmentRepository.findByUserId(request.getUserId());
        List<Subject> subjects = subjectRepository.findByUserId(request.getUserId());

        String prompt = buildPrompt(request.getQuestion(), assignments, subjects);

        try {
            Client client = Client.builder()
                    .apiKey(apiKey)
                    .build();

            GenerateContentResponse result = client.models.generateContent(
                    "gemini-2.0-flash",
                    prompt,
                    null
            );

            response.put("success", true);
            response.put("question", request.getQuestion());
            response.put("answer", result.text());

            return response;

        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Gagal menghubungi Gemini API");
            response.put("error", e.getMessage());
            return response;
        }
    }

    private String buildPrompt(String question, List<Assignment> assignments, List<Subject> subjects) {
        StringBuilder sb = new StringBuilder();

        sb.append("Kamu adalah AI Study Planner. ");
        sb.append("Jawab pertanyaan user hanya berdasarkan data database berikut. ");
        sb.append("Jika data tidak tersedia, katakan bahwa data belum tersedia.\n\n");

        sb.append("DATA SUBJECT:\n");
        for (Subject subject : subjects) {
            sb.append("- ID: ").append(subject.getId())
                    .append(", Nama: ").append(subject.getName())
                    .append("\n");
        }

        sb.append("\nDATA ASSIGNMENT:\n");
        for (Assignment assignment : assignments) {
            sb.append("- ID: ").append(assignment.getId())
                    .append(", Subject ID: ").append(assignment.getSubjectId())
                    .append(", Judul: ").append(assignment.getTitle())
                    .append(", Deskripsi: ").append(assignment.getDescription())
                    .append(", Deadline: ").append(assignment.getDeadline())
                    .append(", Estimasi Jam: ").append(assignment.getEstimatedHours())
                    .append(", Status: ").append(assignment.getStatus())
                    .append("\n");
        }

        sb.append("\nPertanyaan user: ");
        sb.append(question);

        sb.append("\n\nJawab dalam bahasa Indonesia secara singkat dan jelas.");

        return sb.toString();
    }
}