package com.comp.jws_individuell_laboration.repositories;

import com.comp.jws_individuell_laboration.entities.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post, Long> {
}
