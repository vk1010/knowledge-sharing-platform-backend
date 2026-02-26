package com.knowledge.controller;

import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.knowledge.dto.*;
import com.knowledge.service.ArticleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ArticleController {
	
	private final ArticleService articleService;
	
	@PostMapping
	public ResponseEntity<ArticleResponse> createArticle(
			@Valid @RequestBody ArticleRequest request,
			Authentication auth) {
		ArticleResponse response = articleService.createArticle(request, auth.getName());
		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<ArticleResponse> updateArticle(
			@PathVariable Long id,
			@Valid @RequestBody ArticleRequest request,
			Authentication auth) {
		ArticleResponse response = articleService.updateArticle(id, request, auth.getName());
		return ResponseEntity.ok(response);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse> deleteArticle(
			@PathVariable Long id,
			Authentication auth) {
		articleService.deleteArticle(id, auth.getName());
		return ResponseEntity.ok(new ApiResponse("Article deleted successfully", true));
	}
	
	@GetMapping("/public")
	public ResponseEntity<List<ArticleResponse>> getAllArticles() {
		return ResponseEntity.ok(articleService.getAllArticles());
	}
	
	@GetMapping("/public/{id}")
	public ResponseEntity<ArticleResponse> getArticleById(@PathVariable Long id) {
		return ResponseEntity.ok(articleService.getArticleById(id));
	}
	
	@GetMapping("/my-articles")
	public ResponseEntity<List<ArticleResponse>> getMyArticles(Authentication auth) {
		return ResponseEntity.ok(articleService.getMyArticles(auth.getName()));
	}
	
	@GetMapping("/public/search")
	public ResponseEntity<List<ArticleResponse>> searchArticles(
			@RequestParam(required = false, defaultValue = "") String keyword,
			@RequestParam(required = false) String category) {
		return ResponseEntity.ok(articleService.searchArticles(keyword, category));
	}
}
