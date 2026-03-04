package com.hnkharade.harshad.securityApp.controllers;

import com.hnkharade.harshad.securityApp.dto.PostDTO;
import com.hnkharade.harshad.securityApp.services.PostServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/posts")
public class PostController {

    private final PostServiceImpl postService;

    @GetMapping
    public List<PostDTO> getAllPosts() {
        return postService.getAllPosts();
    }

    @GetMapping(path = "/{postId}")
    public PostDTO getPostById(@PathVariable Long postId) {
        return postService.getPostById(postId);
    }

    @PostMapping
    public PostDTO createNewPost(@RequestBody PostDTO inputPost) {
       PostDTO savedPost = postService.createNewPost(inputPost);
        System.out.println("New Post created");
        return savedPost;
    }

    @PutMapping(path = "/{postId}")
    public PostDTO updatePost(@RequestBody PostDTO inputPost, @PathVariable Long postId) {
        PostDTO savedPost = postService.updatePost(inputPost, postId);
        return savedPost;
    }
}
