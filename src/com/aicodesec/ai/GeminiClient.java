package com.aicodesec.ai;

public class GeminiClient implements AIClient {

    private final String apiKey;

    public GeminiClient(String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    public String analyze(String code) {
        // TODO Gemini API
        return "Gemini AI: Analysis done!";
    }

	@Override
	public void validate() throws Exception {
		// TODO Auto-generated method stub
		
	}
    
}
