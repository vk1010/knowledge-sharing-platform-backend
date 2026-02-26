package com.knowledge.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.knowledge.dto.*;
import com.knowledge.entities.*;
import com.knowledge.exception.*;
import com.knowledge.repository.*;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ArticleServiceImpl implements ArticleService {
	
	private final ArticleRepository articleRepository;
	
	private final UserRepository userRepository;
	
	@Override
	@Transactional
	public ArticleResponse createArticle(ArticleRequest request, String userEmail) {
		User author = userRepository.findByEmail(userEmail)
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));
		
		Article article = Article.builder()
				.title(request.getTitle())
				.content(request.getContent())
				.summary(request.getSummary())
				.category(request.getCategory())
				.tags(request.getTags())
				.author(author)
				.build();
		
		article = articleRepository.save(article);
		return mapToResponse(article);
	}
	
	@Override
	@Transactional
	public ArticleResponse updateArticle(Long id, ArticleRequest request, String userEmail) {
		Article article = articleRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Article not found"));
		
		if (!article.getAuthor().getEmail().equals(userEmail)) {
			throw new UnauthorizedException("You can only edit your own articles");
		}
		
		article.setTitle(request.getTitle());
		article.setContent(request.getContent());
		article.setSummary(request.getSummary());
		article.setCategory(request.getCategory());
		article.setTags(request.getTags());
		
		article = articleRepository.save(article);
		return mapToResponse(article);
	}
	
	@Override
	@Transactional
	public void deleteArticle(Long id, String userEmail) {
		Article article = articleRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Article not found"));
		
		if (!article.getAuthor().getEmail().equals(userEmail)) {
			throw new UnauthorizedException("You can only delete your own articles");
		}
		
		articleRepository.delete(article);
	}
	
	@Override
	public ArticleResponse getArticleById(Long id) {
		Article article = articleRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Article not found"));
		return mapToResponse(article);
	}
	
	@Override
	public List<ArticleResponse> getAllArticles() {
		return articleRepository.findAll().stream()
				.map(this::mapToResponse)
				.collect(Collectors.toList());
	}
	
	@Override
	public List<ArticleResponse> getMyArticles(String userEmail) {
		User user = userRepository.findByEmail(userEmail)
				.orElseThrow(() -> new ResourceNotFoundException("User not found"));
		
		return articleRepository.findByAuthorId(user.getId()).stream()
				.map(this::mapToResponse)
				.collect(Collectors.toList());
	}
	
	@Override
	public List<ArticleResponse> searchArticles(String keyword, String category) {
		List<Article> articles;
		
		if (category != null && !category.isEmpty()) {
			articles = articleRepository.searchArticlesByCategory(keyword, category);
		} else {
			articles = articleRepository.searchArticles(keyword);
		}
		
		return articles.stream()
				.map(this::mapToResponse)
				.collect(Collectors.toList());
	}
	
	private ArticleResponse mapToResponse(Article article) {
		return ArticleResponse.builder()
				.id(article.getId())
				.title(article.getTitle())
				.content(article.getContent())
				.summary(article.getSummary())
				.category(article.getCategory())
				.tags(article.getTags())
				.authorName(article.getAuthor().getUsername())
				.authorId(article.getAuthor().getId())
				.createdAt(article.getCreatedAt())
				.updatedAt(article.getUpdatedAt())
				.build();
	}
}
