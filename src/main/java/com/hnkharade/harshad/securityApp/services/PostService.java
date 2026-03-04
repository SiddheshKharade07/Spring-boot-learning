package com.hnkharade.harshad.securityApp.services;

import com.hnkharade.harshad.securityApp.dto.PostDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PostService {

    List<PostDTO> getAllPosts();

    PostDTO getPostById(Long id);

    PostDTO createNewPost(PostDTO inputPost);

    PostDTO updatePost(PostDTO inputPost, Long postId);
}
