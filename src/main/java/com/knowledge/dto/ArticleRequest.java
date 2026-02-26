package com.knowledge.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArticleRequest {
	
	@NotBlank(message = "Title is required")
	@Size(max = 200)
	private String title;
	
	@NotBlank(message = "Content is required")
	private String content;
	
	@NotBlank(message = "Category is required")
	private String category;
	
	private String tags;
	
	private String summary;
}
