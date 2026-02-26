package com.knowledge.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.knowledge.dto.*;
import com.knowledge.service.AIService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
public class AIController {
	
	@Autowired
	private AIService aiService;
	
	@PostMapping("/assist")
	public ResponseEntity<AIResponse> getAIAssistance(@Valid @RequestBody AIRequest request) {
		AIResponse response = aiService.processAIRequest(request);
		return ResponseEntity.ok(response);
	}
}
