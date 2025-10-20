package com.example.blogapp.service;

import com.example.blogapp.model.Post;
import com.example.blogapp.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    // Récupérer tous les posts par ordre décroissant de date
    public List<Post> getAllPosts() {
        return postRepository.findAllByOrderByCreatedAtDesc();
    }

    // Récupérer un post par son id
    public Optional<Post> getPostById(Long id) {
        return postRepository.findById(id);
    }

    // Créer un nouveau post
    public Post createPost(Post post) {
        return postRepository.save(post);
    }

    // Mettre à jour un post existant
    public Post updatePost(Post post) {
        return postRepository.save(post);
    }

    // Supprimer un post
    public void deletePost(Long id) {
        postRepository.deleteById(id);
    }

    // Rechercher des posts par titre
    public List<Post> searchPostsByTitle(String title) {
        return postRepository.findByTitleContainingOrderByCreatedAtDesc(title);
    }
}
