package com.example.bedrock.dto;

import jakarta.validation.constraints.NotBlank;

public class LlmRequest {

    @NotBlank
    private String prompt;

    public String getPrompt() {
        return prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }
}
