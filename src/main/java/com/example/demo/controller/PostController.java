package com.example.demo.controller;

import com.example.demo.model.Post;
import com.example.demo.model.User;
import com.example.demo.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
public class PostController {

    @Autowired
    private PostService postService;

    /** 메인 페이지 - 게시글 목록 */
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("posts", postService.findAll());
        return "index";
    }

    /** 게시글 작성 (로그인된 사용자만 가능) */
    @PostMapping("/post")
    public String create(Post post, HttpSession session) {
        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/user/login";
        }

        post.setAuthor(user.getUsername());
        postService.save(post);
        return "redirect:/";
    }

    /** 게시글 상세보기 */
    @GetMapping("/post/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Post post = postService.findById(id);
        if (post != null) {
            post.setViews(post.getViews() + 1);
            postService.save(post);
            model.addAttribute("post", post);
            return "post/detail";
        }
        return "redirect:/";
    }

    /** 게시글 수정 폼 (작성자만 접근 가능) */
    @GetMapping("/post/edit/{id}")
    public String editForm(@PathVariable Long id, HttpSession session, Model model) {
        Post post = postService.findById(id);
        User user = (User) session.getAttribute("user");

        if (user == null || !post.getAuthor().equals(user.getUsername())) {
            return "redirect:/";
        }

        model.addAttribute("post", post);
        return "post/edit";
    }

    /** 게시글 수정 처리 */
    @PostMapping("/post/edit")
    public String edit(Post post, HttpSession session) {
        User user = (User) session.getAttribute("user");
        Post existing = postService.findById(post.getId());

        if (user != null && existing != null && existing.getAuthor().equals(user.getUsername())) {
            existing.setTitle(post.getTitle());
            existing.setContent(post.getContent());
            postService.save(existing);
        }

        return "redirect:/";
    }

    /** 게시글 삭제 (작성자만 가능) */
    @GetMapping("/post/delete/{id}")
    public String delete(@PathVariable Long id, HttpSession session) {
        Post post = postService.findById(id);
        User user = (User) session.getAttribute("user");

        if (user != null && post != null && post.getAuthor().equals(user.getUsername())) {
            postService.delete(id);
        }

        return "redirect:/";
    }
}
