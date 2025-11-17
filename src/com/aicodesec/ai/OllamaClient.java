package com.aicodesec.ai;

public class OllamaClient implements AIClient {

    private final String apiKey; // may not be used

    public OllamaClient(String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    public String analyze(String code) {
        return "Ollama Local Model Response";
    }

	@Override
	public void validate() throws Exception {
		// TODO Auto-generated method stub
		
	}
    
   
}
