package com.example.tp_web_dynamique.blog.service;

import com.example.tp_web_dynamique.blog.model.Article;
import com.example.tp_web_dynamique.blog.repository.ArticleRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public List<Article> getAll() {
        return articleRepository.findAll()
                .stream()
                .filter(a -> a != null)
                .filter(a -> a.getTitle() != null && !a.getTitle().isBlank())
                .toList();
    }

    public Article getById(Long id) {
        return articleRepository.findById(id).orElse(null);
    }

    public Article save(Article article) {
        return articleRepository.save(article);
    }

    public Article update(Long id, Article updatedArticle) {
        Article existing = articleRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }

        existing.setTitle(updatedArticle.getTitle());
        existing.setContent(updatedArticle.getContent());

        return articleRepository.save(existing);
    }

    public void deleteById(Long id) {
        articleRepository.deleteById(id);
    }
}