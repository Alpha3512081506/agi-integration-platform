package com.agi.agi_integration_platform.repository;


import com.agi.agi_integration_platform.entities.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository extends JpaRepository<Article, Long> {
}
