package com.aicodesec.ai;

/**
 * Base interface for any AI Model client (OpenAI, Gemini, Ollama, etc.)
 * 
 * Each implementation must:
 *  - Accept an API key (if needed)
 *  - Validate the key using a lightweight API request
 *  - Analyze code and return a formatted vulnerability report
 */
public interface AIClient {

    /**
     * Analyze source code and return a vulnerability report.
     *
     * @param code Full source code text
     * @return Vulnerability report from the AI model
     * @throws Exception if API call fails or model errors
     */
    String analyze(String code) throws Exception;

    /**
     * Validate whether the API key (or connection for local models)
     * is valid. Called BEFORE first analyze() in the handler.
     *
     * @throws Exception if validation fails (invalid key, network error, etc.)
     */
    void validate() throws Exception;
}
