package com.example.tp_web_dynamique.blog.controller;

import com.example.tp_web_dynamique.blog.model.Article;
import com.example.tp_web_dynamique.blog.model.Comment;
import com.example.tp_web_dynamique.blog.repository.CommentRepository;
import com.example.tp_web_dynamique.blog.service.ArticleService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.security.core.Authentication;
import org.springframework.transaction.annotation.Transactional;

@Controller
@RequestMapping("/articles")
public class ArticleWebController {

    private final ArticleService articleService;
    private final CommentRepository commentRepository;

    public ArticleWebController(
            ArticleService articleService,
            CommentRepository commentRepository
    ) {
        this.articleService = articleService;
        this.commentRepository = commentRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("articles", articleService.getAll());
        return "blog/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("article", new Article());
        return "blog/form";
    }

    @PostMapping
    public String save(@ModelAttribute Article article) {
        articleService.save(article);
        return "redirect:/articles";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {
        Article article = articleService.getById(id);
        if (article == null) {
            return "redirect:/articles";
        }
        model.addAttribute("article", article);
        model.addAttribute("comments", commentRepository.findAllByArticleId(id));
        return "blog/detail";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Article article = articleService.getById(id);
        if (article == null) {
            return "redirect:/articles";
        }
        model.addAttribute("article", article);
        return "blog/form";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Article article) {
        articleService.update(id, article);
        return "redirect:/articles";
    }

    @Transactional
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        commentRepository.deleteByArticleId(id);
        articleService.deleteById(id);
        return "redirect:/articles";
    }

    @PostMapping("/{articleId}/comments/delete/{commentId}")
    public String deleteComment(@PathVariable Long articleId,
                                @PathVariable Long commentId,
                                Authentication authentication,
                                RedirectAttributes redirectAttributes) {

        Comment target = commentRepository.findById(commentId).orElse(null);
        if (target == null) {
            return "redirect: