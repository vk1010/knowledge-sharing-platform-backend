package com.knowledge.dto;

import java.time.LocalDateTime;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArticleResponse {
	private Long id;
	private String title;
	private String content;
	private String summary;
	private String category;
	private String tags;
	private String authorName;
	private Long authorId;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
}