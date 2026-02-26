package com.knowledge.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AIRequest {
	
	@NotBlank(message = "Content is required")
	private String content;
	
	@NotBlank(message = "Action type is required")
	private String action; // IMPROVE, SUMMARIZE, SUGGEST_TAGS, SUGGEST_TITLE
	
	private String title;
}
