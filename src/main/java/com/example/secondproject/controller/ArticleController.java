package com.example.secondproject.controller;

import com.example.secondproject.entity.Article;
import com.example.secondproject.repository.ArticleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/articles")
public class ArticleController {

    private final ArticleRepository articleRepository;

    // 목록 확인 /articles
    @GetMapping
    public String list(Model model){
        model.addAttribute("title", "글 목록");
        model.addAttribute("articles", articleRepository.findAll());
        return "articles/list";
    }

    // 글 작성 폼 /articles/new
    @GetMapping("/new")
    public String newForm(Model model){
        model.addAttribute("title", "글 작성");
        model.addAttribute("article", new Article());
        return "articles/new";
    }

    // 글 저장 후 목록 리다이렉트 /articles/new
    @PostMapping("/new")
    public String create(@ModelAttribute Article article){
        articleRepository.save(article);
        return "redirect:/articles";
    }

    // 글 상세보기 /articles/{id}
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model){
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 글이 존재하지 않습니다. id=" + id));
        model.addAttribute("title", "글 상세");
        model.addAttribute("article", article);
        return "articles/detail";
    }

    // 글 수정 폼 /articles/{id}/edit
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model){
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 글이 존재하지 않습니다. id=" + id));
        model.addAttribute("title", "글 수정");
        model.addAttribute("article", article);
        return "articles/edit";
    }

    // 글 수정 후 상세 페이지 리다이렉트 /articles/{id}/edit
    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id, @ModelAttribute Article form){
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("글이 존재하지 않습니다. id=" + id));
        article.setTitle(form.getTitle());
        article.setContent(form.getContent());
        article.setAuthor(form.getAuthor());
        articleRepository.save(article);
        return "redirect:/articles/" + id;
    }

    // 글 삭제 후 목록 리다이렉트 /articles/{id}/delete
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id){
        articleRepository.deleteById(id);
        return "redirect:/articles";
    }
}