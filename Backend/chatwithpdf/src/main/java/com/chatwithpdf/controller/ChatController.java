package com.chatwithpdf.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.chatwithpdf.model.ChatRequest;
import com.chatwithpdf.model.ChatResponse;
import com.chatwithpdf.service.GeminiService;
import com.chatwithpdf.service.MemoryStore;

@RestController
@CrossOrigin(origins = "*")
public class ChatController {

    @Autowired
    private MemoryStore memoryStore;

    @Autowired
    private GeminiService geminiService;

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {

        String pdf = memoryStore.getPdfText();

        if (pdf == null || pdf.isEmpty()) {
            return new ChatResponse("Please upload a PDF first.");
        }

        
        
        String answer = geminiService.ask(
                request.getQuestion(),
                pdf
        );

        return new ChatResponse(answer);
    }
}