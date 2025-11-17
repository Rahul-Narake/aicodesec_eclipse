package com.aicodesec.ai;

public class AIClientFactory {

    public static AIClient create(String provider, String apiKey) {

        switch (provider) {
            case "OpenAI":
                return new OpenAIClient(apiKey);

            case "Gemini":
                return new GeminiClient(apiKey);

            case "Local-Ollama":
                return new OllamaClient(apiKey);

            default:
                throw new RuntimeException("Unknown provider: " + provider);
        }
    }
}
