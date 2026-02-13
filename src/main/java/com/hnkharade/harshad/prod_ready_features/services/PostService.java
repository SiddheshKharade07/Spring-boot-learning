package com.hnkharade.harshad.prod_ready_features.services;

import com.hnkharade.harshad.prod_ready_features.dto.PostDTO;
import com.hnkharade.harshad.prod_ready_features.entities.PostEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface PostService {

    List<PostDTO> getAllPosts();

    PostDTO getPostById(Long id);

    PostDTO createNewPost(PostDTO inputPost);

    PostDTO updatePost(PostDTO inputPost, Long postId);
}
