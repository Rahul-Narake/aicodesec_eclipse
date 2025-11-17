package com.aicodesec.ai;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.json.JSONObject;



public class OpenAIClient implements AIClient {

    private final String apiKey;

    public OpenAIClient(String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    public String analyze(String code) throws Exception {

        HttpClient client = HttpClient.newHttpClient();

        String prompt =
            "Analyze this Java code for security vulnerabilities.\n\n" +
            code +
            "\n\nGive a clear and structured vulnerability report.";

        // Valid request body for OpenAI Responses API
        String jsonBody = """
        {
          "model": "gpt-4o-mini",
          "input": [
            {
              "role": "user",
              "content": "%s"
            }
          ]
        }
        """.formatted(prompt.replace("\"", "\\\""));

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://api.openai.com/v1/responses"))
            .header("Content-Type", "application/json")
            .header("Authorization", "Bearer " + apiKey)
            .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
            .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 401) {
            throw new Exception("Invalid or expired OpenAI API Key");
        }

        JSONObject json = new JSONObject(response.body());

        // Extract final text output
        return json.optString("output_text", "No output text returned.");
    }


    @Override
    public void validate() throws Exception {

        HttpClient client = HttpClient.newHttpClient();

        // cheap validation: 1-token response
        String jsonBody = """
        {
          "model": "gpt-4o-mini",
          "input": "test"
        }
        """;

        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://api.openai.com/v1/responses"))
            .header("Content-Type", "application/json")
            .header("Authorization", "Bearer " + apiKey)
            .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
            .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 401) {
            throw new Exception("Invalid or expired OpenAI API Key");
        }

        if (response.statusCode() < 200 || response.statusCode() > 299) {
            throw new Exception("OpenAI validation failed: " + response.body());
        }
    }
}
