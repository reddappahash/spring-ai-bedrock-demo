package com.example.bedrock.controller;

import com.example.bedrock.dto.LlmRequest;
import com.example.bedrock.dto.LlmResponse;
import com.example.bedrock.service.LlmService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/llm")
@RequiredArgsConstructor
public class LlmController {

    private final LlmService llmService;

    @PostMapping("/generate")
    public LlmResponse generate(@Valid @RequestBody LlmRequest request) {

        String output = llmService.generateText(request.getPrompt());

        return new LlmResponse(output);
    }
}
