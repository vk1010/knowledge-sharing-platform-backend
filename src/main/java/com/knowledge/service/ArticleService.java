package com.knowledge.service;

import com.knowledge.dto.*;
import java.util.List;

public interface ArticleService {
	
	ArticleResponse createArticle(ArticleRequest request, String userEmail);
	
	ArticleResponse updateArticle(Long id, ArticleRequest request, String userEmail);
	
	void deleteArticle(Long id, String userEmail);
	
	ArticleResponse getArticleById(Long id);
	
	List<ArticleResponse> getAllArticles();
	
	List<ArticleResponse> getMyArticles(String userEmail);
	
	List<ArticleResponse> searchArticles(String keyword, String category);
}
