package com.agi.agi_integration_platform.service.impl;

import com.agi.agi_integration_platform.entities.Article;
import com.agi.agi_integration_platform.repository.ArticleRepository;
import com.agi.agi_integration_platform.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.List;

@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleRepository repository;

    @Override
    public Article enregistrer(Article article) {
        return repository.save(article);
    }

    @Override
    public Article trouverParId(Long id) {
        Optional<Article> byId = repository.findById(id);
        if (byId.isPresent()) {
            return byId.get();
        }
        return null;
    }

    @Override
    public List<Article> listerTous() {
        return repository.findAll();
    }

    @Override
    public void supprimer(Long id) {
        repository.deleteById(id);
    }
}
