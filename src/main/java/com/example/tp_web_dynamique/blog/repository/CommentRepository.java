package com.example.tp_web_dynamique.blog.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.tp_web_dynamique.blog.model.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {
}