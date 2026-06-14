package com.example.tp_web_dynamique.blog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.tp_web_dynamique.blog.model.Comment;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    @Query("SELECT c FROM Comment c WHERE c.article.id = :articleId ORDER BY c.id ASC")
    List<Comment> findAllByArticleId(@Param("articleId") Long articleId);

    void deleteByArticleId(Long articleId);
}
