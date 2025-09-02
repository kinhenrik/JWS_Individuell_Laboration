package com.comp.jws_individuell_laboration.services;

import com.comp.jws_individuell_laboration.entities.Post;
import com.comp.jws_individuell_laboration.repositories.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostService implements PostServiceInterface {

    private final PostRepository postRepository;

    @Autowired
    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @Override
    public List<Post> getAllPosts() {
        if (!postRepository.findAll().isEmpty()) {
            return postRepository.findAll();
        }
        System.out.println("No posts found.");
        return null;
    }

    @Override
    public Post getPostById(Long id) {
        if (postRepository.findById(id).isPresent()) {
            return postRepository.findById(id).get();
        }
        System.out.println("Post with id " + id + " does not exist.");
        return null;
    }

    @Override
    public Post newPost(Post post) {
        if (post.getTitle() == null) {
            System.out.println("Post needs to have a title.");
            return null;
        }
        if (post.getContent() == null) {
            System.out.println("Post needs to contain content.");
            return null;
        }
        if (post.getPublishDate() == null) {
            System.out.println("Post needs a publish date.");
            return null;
        }

        return postRepository.save(post);
    }

    @Override
    public Post updatePost(Post post) {
        Optional<Post> postToUpdate = postRepository.findById(post.getId());
        if (postToUpdate.isEmpty()) {
            System.out.println("Post with id " + post.getId() + " does not exist.");
            return null;
        }

        if (post.getTitle() != null) {
            postToUpdate.get().setTitle(post.getTitle());
        }
        if (post.getContent() != null) {
            postToUpdate.get().setContent(post.getContent());
        }
        if (post.getPublishDate() != null) {
            postToUpdate.get().setPublishDate(post.getPublishDate());
        }

        return postRepository.save(postToUpdate.get());
    }

    @Override
    public void deletePostById(Long id) {
        Optional<Post> postToDelete = postRepository.findById(id);
        if (postToDelete.isPresent()) {
            postRepository.deleteById(id);
            System.out.println("Post with id " + id + " has been deleted.");
        }
    }

    @Override
    public String countNumberOfPosts() {
        return "Total number of posts: " + postRepository.findAll().size();
    }

}
