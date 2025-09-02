package com.comp.jws_individuell_laboration.controllers;


import com.comp.jws_individuell_laboration.entities.Post;
import com.comp.jws_individuell_laboration.services.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v2")
public class PostController {

    private final PostService postService;

    @Autowired
    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/posts")
    @ResponseBody
    public ResponseEntity<List<Post>> allPosts() {
        return new ResponseEntity<>(postService.getAllPosts(), HttpStatus.OK);
    }

    @GetMapping("/post/{id}")
    @ResponseBody
    public ResponseEntity<Post> postById(@PathVariable Long id) {
        Post postToReturn = postService.getPostById(id);
        if (postToReturn != null) {
            return new ResponseEntity<>(postToReturn, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/newpost")
    @ResponseBody
    public ResponseEntity<Post> newPost(@RequestBody Post post, @AuthenticationPrincipal Jwt jwt) {
        String userId = jwt.getClaimAsString("sub");
        String userName = jwt.getClaimAsString("preferred_username");

        if (post == null) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }

        if (userId.equals(post.getUser().getId())) {
            postService.newPost(post);
            System.out.println("New post has been created by '" + userName + "' with id '" + userId + "'");
            return new ResponseEntity<>(post, HttpStatus.CREATED);
        } else {
            System.out.println("User id and author does not match.");
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
    }

    @PutMapping("/updatepost")
    @ResponseBody
    public ResponseEntity<Post> updatePost(@RequestBody Post post, @AuthenticationPrincipal Jwt jwt) {
        String userId = jwt.getClaimAsString("sub");
        Post oldPost = postService.getPostById(post.getId());

        if (oldPost == null) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }

        if (post.getUser() == null && post.getContent() == null && post.getTitle() == null && post.getPublishDate() == null) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }

        if (userId.equals(oldPost.getUser().getId())) {
            postService.updatePost(post);
            return new ResponseEntity<>(post, HttpStatus.OK);
        } else {
            System.out.println("User does not match author.");
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
    }

    @DeleteMapping("/deletepost/{id}")
    @ResponseBody
    public ResponseEntity<String> deletePost(@PathVariable Long id, @AuthenticationPrincipal Jwt jwt) {
        Post postToDelete = postService.getPostById(id);
        String userId = jwt.getClaimAsString("sub");

        Map<String, Object> resourceAccess = jwt.getClaimAsMap("resource_access");
        Map<String, Object> resource = (Map<String, Object>) resourceAccess.get(jwt.getClaimAsString("azp"));
        Collection<String> resourceRoles = (Collection<String>) resource.get("roles");
        boolean isAdmin = resourceRoles.contains("ADMIN");

        if (postToDelete == null) {
            return new ResponseEntity<>("Post with id " + id + " was not found", HttpStatus.NOT_FOUND);
        }

        if (userId.equals(postToDelete.getUser().getId()) || isAdmin) {
            postService.deletePostById(id);
            return new ResponseEntity<>("Post with id " + id + " has been deleted", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("User is not authorized to delete this post.", HttpStatus.UNAUTHORIZED);
        }

    }

    @GetMapping("/count")
    @ResponseBody
    public ResponseEntity<String> countPosts() {
        return new ResponseEntity<>(postService.countNumberOfPosts(), HttpStatus.OK);
    }

}
