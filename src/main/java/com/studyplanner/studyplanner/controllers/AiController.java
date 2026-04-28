package com.studyplanner.studyplanner.controllers;

import com.studyplanner.studyplanner.dto.AiChatRequest;
import com.studyplanner.studyplanner.services.AiService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

//@RestController
//@RequestMapping("/api/ai")
@CrossOrigin
public class AiController {

    private final AiService service;

    public AiController(AiService service) {
        this.service = service;
    }

    @PostMapping("/chat")
    public Map<String, Object> chat(@RequestBody AiChatRequest request) {
        return service.chat(request);
    }
}