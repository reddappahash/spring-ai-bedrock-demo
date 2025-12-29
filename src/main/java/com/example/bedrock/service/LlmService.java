package com.example.bedrock.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.services.bedrockruntime.BedrockRuntimeClient;
import software.amazon.awssdk.services.bedrockruntime.model.InvokeModelRequest;
import software.amazon.awssdk.services.bedrockruntime.model.InvokeModelResponse;

@Service
@RequiredArgsConstructor
public class LlmService {

    private final BedrockRuntimeClient bedrockClient;

    private final String modelId = "anthropic.claude-3-sonnet-20240229-v1:0";

    public String generateText(String prompt) {

        String payload = """
            {
              "messages": [
                {
                  "role": "user",
                  "content": [{"type": "text", "text": "%s"}]
                }
              ],
              "max_tokens": 256
            }
            """.formatted(prompt);

        InvokeModelRequest request = InvokeModelRequest.builder()
                .modelId(modelId)
                .body(SdkBytes.fromUtf8String(payload))   // <-- FIXED
                .contentType("application/json")
                .accept("application/json")
                .build();

        InvokeModelResponse response = bedrockClient.invokeModel(request);

        return response.body().asUtf8String();
    }
}