package com.example.bedrock.dto;

public class LlmResponse {

    private String response;

    public LlmResponse(String response) {
        this.response = response;
    }

    public String getResponse() {
        return response;
    }
}
