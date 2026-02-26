package com.knowledge.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AIResponse {
	private String result;
	private String action;
}
