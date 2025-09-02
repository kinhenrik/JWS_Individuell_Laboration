package com.comp.jws_individuell_laboration.services;

import com.comp.jws_individuell_laboration.entities.Post;

import java.util.List;

public interface PostServiceInterface {

    List<Post> getAllPosts();
    Post getPostById(Long id);
    Post newPost(Post post);
    Post updatePost(Post post);
    void deletePostById(Long id);
    String countNumberOfPosts();

}
