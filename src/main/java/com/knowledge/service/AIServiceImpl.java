package com.knowledge.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.knowledge.dto.*;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import jakarta.annotation.PostConstruct;

import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class AIServiceImpl implements AIService {
	
	@Value("${gemini.api.key:}")
	private String apiKey;
	
	private final RestTemplate restTemplate;
	
	private static final String GEMINI_API_URL = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent";
	
	@PostConstruct
	public void init() {
		log.info("AIServiceImpl initialized");
		log.info("API Key present: {}", apiKey != null && !apiKey.isEmpty());
		log.info("API Key length: {}", apiKey != null ? apiKey.length() : 0);
	}
	
	@Override
	public AIResponse processAIRequest(AIRequest request) {
		log.info("Processing AI request - Action: {}", request.getAction());
		log.info("API Key check - null: {}, empty: {}, placeholder: {}", 
				apiKey == null, 
				apiKey != null && apiKey.isEmpty(), 
				apiKey != null && apiKey.equals("YOUR_GEMINI_API_KEY_HERE"));
		
		// Fallback to mock if no API key
		if (apiKey == null || apiKey.isEmpty() || apiKey.equals("YOUR_GEMINI_API_KEY_HERE")) {
			log.warn("Using mock response - API key not configured properly");
			return mockResponse(request);
		}
		
		String result;
		try {
			switch (request.getAction().toUpperCase()) {
				case "IMPROVE":
					result = improveContent(request.getContent());
					break;
				case "SUMMARIZE":
					result = generateSummary(request.getContent());
					break;
				case "SUGGEST_TAGS":
					result = suggestTags(request.getContent());
					break;
				case "SUGGEST_TITLE":
					result = suggestTitle(request.getContent());
					break;
				default:
					result = "Unknown action";
			}
		} catch (Exception e) {
			log.error("Error calling Gemini API: {}", e.getMessage(), e);
			return mockResponse(request);
		}
		
		return AIResponse.builder()
				.result(result)
				.action(request.getAction())
				.build();
	}
	
	private String improveContent(String content) {
		String prompt = "Improve the following article content for clarity, grammar, and readability. Return only the improved content:\n\n" + content;
		return callGemini(prompt);
	}
	
	private String generateSummary(String content) {
		String prompt = "Generate a concise 2-3 sentence summary of the following article:\n\n" + content;
		return callGemini(prompt);
	}
	
	private String suggestTags(String content) {
		String prompt = "Suggest 5 relevant tags (comma-separated only, no explanation) for the following article:\n\n" + content;
		return callGemini(prompt);
	}
	
	private String suggestTitle(String content) {
		String prompt = "Suggest a catchy and descriptive title (just the title, no explanation) for the following article:\n\n" + content;
		return callGemini(prompt);
	}
	
	private String callGemini(String prompt) {
		String url = GEMINI_API_URL + "?key=" + apiKey;
		
		// Build request body
		Map<String, Object> requestBody = new HashMap<>();
		List<Map<String, Object>> contents = new ArrayList<>();
		Map<String, Object> content = new HashMap<>();
		List<Map<String, String>> parts = new ArrayList<>();
		Map<String, String> part = new HashMap<>();
		part.put("text", prompt);
		parts.add(part);
		content.put("parts", parts);
		contents.add(content);
		requestBody.put("contents", contents);
		
		// Set headers
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		
		HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
		
		// Call API
		ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.POST, entity, Map.class);
		
		// Extract text from response
		if (response.getBody() != null) {
			List<Map<String, Object>> candidates = (List<Map<String, Object>>) response.getBody().get("candidates");
			if (candidates != null && !candidates.isEmpty()) {
				Map<String, Object> candidate = candidates.get(0);
				Map<String, Object> contentMap = (Map<String, Object>) candidate.get("content");
				List<Map<String, String>> partsList = (List<Map<String, String>>) contentMap.get("parts");
				if (partsList != null && !partsList.isEmpty()) {
					return partsList.get(0).get("text");
				}
			}
		}
		
		return "Unable to generate response";
	}
	
	// Mock fallback
	private AIResponse mockResponse(AIRequest request) {
		String result;
		switch (request.getAction().toUpperCase()) {
			case "IMPROVE":
				result = "Improved version: " + request.getContent() + "\n\n[Mock response - Add Gemini API key to use real AI]";
				break;
			case "SUMMARIZE":
				String[] words = request.getContent().split("\\s+");
				int summaryLength = Math.min(50, words.length);
				StringBuilder summary = new StringBuilder();
				for (int i = 0; i < summaryLength; i++) {
					summary.append(words[i]).append(" ");
				}
				result = summary.toString().trim() + "...";
				break;
			case "SUGGEST_TAGS":
				result = "Java, Spring Boot, Backend, API, Tutorial";
				break;
			case "SUGGEST_TITLE":
				String[] titleWords = request.getContent().split("\\s+");
				int titleLength = Math.min(8, titleWords.length);
				StringBuilder title = new StringBuilder();
				for (int i = 0; i < titleLength; i++) {
					title.append(titleWords[i]).append(" ");
				}
				result = title.toString().trim();
				break;
			default:
				result = "Unknown action";
		}
		return AIResponse.builder().result(result).action(request.getAction()).build();
	}
}
