package com.knowledge.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.knowledge.entities.Article;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
	
	List<Article> findByAuthorId(Long authorId);
	
	List<Article> findByCategory(String category);
	
	@Query("SELECT a FROM Article a WHERE " +
	       "LOWER(a.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
	       "LOWER(a.content) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
	       "LOWER(a.tags) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	List<Article> searchArticles(@Param("keyword") String keyword);
	
	@Query("SELECT a FROM Article a WHERE a.category = :category AND " +
	       "(LOWER(a.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
	       "LOWER(a.content) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
	       "LOWER(a.tags) LIKE LOWER(CONCAT('%', :keyword, '%')))")
	List<Article> searchArticlesByCategory(@Param("keyword") String keyword, @Param("category") String category);
}
