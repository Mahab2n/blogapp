package com.example.blogapp.controller;

import com.example.blogapp.model.Post;
import com.example.blogapp.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/posts")
public class PostController {

    @Autowired
    private PostService postService;

    // Afficher tous les posts
    @GetMapping
    public String getAllPosts(Model model, @RequestParam(required = false) String search) {
        if (search != null && !search.isEmpty()) {
            model.addAttribute("posts", postService.searchPostsByTitle(search));
            model.addAttribute("search", search);
        } else {
            model.addAttribute("posts", postService.getAllPosts());
        }
        return "posts/list";
    }

    // Afficher le formulaire de création d'un post
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("post", new Post());
        return "posts/create";
    }

    // Créer un nouveau post
    @PostMapping
    public String createPost(@ModelAttribute Post post) {
        postService.createPost(post);
        return "redirect:/posts";
    }

    // Afficher un post spécifique
    @GetMapping("/{id}")
    public String getPostById(@PathVariable Long id, Model model) {
        Optional<Post> post = postService.getPostById(id);
        if (post.isPresent()) {
            model.addAttribute("post", post.get());
            model.addAttribute("comment", new com.example.blogapp.model.Comment());
            return "posts/view";
        }
        return "redirect:/posts";
    }

    // Afficher le formulaire d'édition d'un post
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Post> post = postService.getPostById(id);
        if (post.isPresent()) {
            model.addAttribute("post", post.get());
            return "posts/edit";
        }
        return "redirect:/posts";
    }

    // Mettre à jour un post
    @PostMapping("/{id}")
    public String updatePost(@PathVariable Long id, @ModelAttribute Post post) {
        Optional<Post> existingPost = postService.getPostById(id);
        if (existingPost.isPresent()) {
            Post postToUpdate = existingPost.get();
            postToUpdate.setTitle(post.getTitle());
            postToUpdate.setContent(post.getContent());
            postService.updatePost(postToUpdate);
        }
        return "redirect:/posts";
    }

    // Supprimer un post
    @GetMapping("/{id}/delete")
    public String deletePost(@PathVariable Long id) {
        postService.deletePost(id);
        return "redirect:/posts";
    }

    // Page d'accueil redirige vers la liste des posts
    @GetMapping("/")
    public String home() {
        return "redirect:/posts";
    }
}
