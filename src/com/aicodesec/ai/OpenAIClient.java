package com.aicodesec.ai;

public class OpenAIClient implements AIClient {

    private final String apiKey;

    public OpenAIClient(String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    public String analyze(String code) {
        // TODO: Call OpenAI API
        return "OpenAI: Vulnerability Report for code length " + code.length();
    }
}
