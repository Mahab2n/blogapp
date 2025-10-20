package com.example.blogapp.controller;

import com.example.blogapp.model.Comment;
import com.example.blogapp.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    // Ajouter un commentaire à un post
    @PostMapping("/posts/{postId}")
    public String addComment(@PathVariable Long postId, @ModelAttribute Comment comment) {
        commentService.createComment(comment, postId);
        return "redirect:/posts/" + postId;
    }

    // Afficher le formulaire d'édition d'un commentaire
    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Comment> comment = commentService.getCommentById(id);
        if (comment.isPresent()) {
            model.addAttribute("comment", comment.get());
            return "comments/edit";
        }
        return "redirect:/posts";
    }

    // Mettre à jour un commentaire
    @PostMapping("/{id}")
    public String updateComment(@PathVariable Long id, @ModelAttribute Comment comment) {
        Optional<Comment> existingComment = commentService.getCommentById(id);
        if (existingComment.isPresent()) {
            Comment commentToUpdate = existingComment.get();
            commentToUpdate.setAuthor(comment.getAuthor());
            commentToUpdate.setContent(comment.getContent());
            commentService.updateComment(commentToUpdate);
            return "redirect:/posts/" + commentToUpdate.getPost().getId();
        }
        return "redirect:/posts";
    }

    // Supprimer un commentaire
    @GetMapping("/{id}/delete")
    public String deleteComment(@PathVariable Long id) {
        Optional<Comment> comment = commentService.getCommentById(id);
        Long postId = null;
        if (comment.isPresent()) {
            postId = comment.get().getPost().getId();
        }
        commentService.deleteComment(id);
        return postId != null ? "redirect:/posts/" + postId : "redirect:/posts";
    }
}


