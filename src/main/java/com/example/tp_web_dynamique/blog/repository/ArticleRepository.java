package com.example.tp_web_dynamique.blog.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tp_web_dynamique.blog.model.Article;

public interface ArticleRepository extends JpaRepository<Article, Long> {
}