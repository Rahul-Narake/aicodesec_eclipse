package com.aicodesec.ai;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class OpenAIClient implements AIClient {

    private final String apiKey;

    public OpenAIClient(String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    public String analyze(String code) throws Exception {

        HttpClient client = HttpClient.newHttpClient();

        String prompt = 
            "Analyze this Java code for security vulnerabilities:\n\n" +
            code +
            "\n\nReturn a clear vulnerability report.";

        String jsonBody = """
        {
          "model": "gpt-4o-mini",
          "input": "%s"
        }
        """.formatted(prompt.replace("\"", "'"));

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://api.openai.com/v1/responses"))
            .header("Content-Type", "application/json")
            .header("Authorization", "Bearer " + apiKey)
            .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
            .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }

    /**
     * Lightweight API key validation:
     * Calls /models endpoint - cheap and fast.
     */
    @Override
    public void validate() throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://api.openai.com/v1/models"))
            .header("Authorization", "Bearer " + apiKey)
            .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new Exception("Invalid or expired OpenAI API Key");
        }
    }
}
