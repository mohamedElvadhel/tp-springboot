package com.example.tp_web_dynamique.blog.controller;

import com.example.tp_web_dynamique.blog.model.Article;
import com.example.tp_web_dynamique.blog.model.Comment;
import com.example.tp_web_dynamique.blog.repository.ArticleRepository;
import com.example.tp_web_dynamique.blog.repository.CommentRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

@Controller
@RequestMapping("/articles")
public class ArticleWebController {

    private final ArticleRepository articleRepository;
    private final CommentRepository commentRepository;

    public ArticleWebController(
            ArticleRepository articleRepository,
            CommentRepository commentRepository
    ) {
        this.articleRepository = articleRepository;
        this.commentRepository = commentRepository;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("articles", articleRepository.findAll());
        return "blog/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("article", new Article());
        return "blog/form";
    }

    @PostMapping
    public String save(@ModelAttribute Article article) {
        articleRepository.save(article);
        return "redirect:/articles";
    }

    @GetMapping("/{id}")
    public String details(@PathVariable Long id, Model model) {

        Article article = articleRepository.findById(id).orElse(null);

        if (article == null) {
            return "redirect:/articles";
        }

        model.addAttribute("article", article);
        model.addAttribute("comment", new Comment());

        return "blog/detail";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {

        Article article = articleRepository.findById(id).orElse(null);

        if (article == null) {
            return "redirect:/articles";
        }

        model.addAttribute("article", article);

        return "blog/form";
    }

    @PostMapping("/update/{id}")
    public String update(
            @PathVariable Long id,
            @ModelAttribute Article article
    ) {

        Article existing = articleRepository.findById(id).orElse(null);

        if (existing == null) {
            return "redirect:/articles";
        }

        existing.setTitle(article.getTitle());
        existing.setContent(article.getContent());

        articleRepository.save(existing);

        return "redirect:/articles";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {

        articleRepository.deleteById(id);

        return "redirect:/articles";
    }

 @PostMapping("/{id}/comments")
public String addComment(@PathVariable Long id,
                         @ModelAttribute Comment comment,
                         Authentication authentication) {

    Article article = articleRepository.findById(id).orElse(null);

    if (article == null) {
        return "redirect:/articles";
    }

    if (authentication != null && authentication.isAuthenticated()
            && !"anonymousUser".equals(authentication.getName())) {

        comment.setAuthor(authentication.getName());
    }

    comment.setArticle(article);
    commentRepository.save(comment);

    return "redirect:/articles/" + id;
}
}