package com.example.blogapp.repository;

import com.example.blogapp.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    // Recherche des posts par titre contenant le terme de recherche
    List<Post> findByTitleContainingOrderByCreatedAtDesc(String title);

    // Récupération des posts par ordre décroissant de date de création
    List<Post> findAllByOrderByCreatedAtDesc();
}
