package com.agi.agi_integration_platform.service;


import com.agi.agi_integration_platform.entities.Article;

import java.util.List;
import java.util.Optional;

public interface ArticleService {
    Article enregistrer(Article article);
    Article trouverParId(Long id);
    List<Article> listerTous();
    void supprimer(Long id);
}
