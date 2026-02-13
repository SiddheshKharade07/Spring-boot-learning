package com.hnkharade.harshad.prod_ready_features.services;

import com.hnkharade.harshad.prod_ready_features.dto.PostDTO;
import com.hnkharade.harshad.prod_ready_features.entities.PostEntity;
import com.hnkharade.harshad.prod_ready_features.repositories.PostRepository;
import com.hnkharade.harshad.prod_ready_features.exceptions.ResourceNotFound;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService{

    private final PostRepository postRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<PostDTO> getAllPosts() {
        return postRepository
                .findAll()
                .stream()
                .map(postEntity -> modelMapper.map(postEntity, PostDTO.class))
                .collect(Collectors.toList());
    }


    public PostDTO getPostById(Long id) {
        PostEntity postEntity = postRepository.findById(id).orElseThrow(() -> new ResourceNotFound("Post not found with ID: " + id));
        return modelMapper.map(postEntity, PostDTO.class);
    }

    @Override
    public PostDTO createNewPost(PostDTO inputPost) {
        PostEntity savedPost = postRepository.save(modelMapper.map(inputPost, PostEntity.class));
        return modelMapper.map(savedPost, PostDTO.class);
    }

    @Override
    public PostDTO updatePost(PostDTO inputPost, Long postId) {
        PostEntity olderPost = postRepository.findById(postId).orElseThrow(() -> new  ResourceNotFound("Post not found with id: " + postId));
        inputPost.setId(postId);
        modelMapper.map(inputPost, olderPost);
        PostEntity savedPost = postRepository.save(olderPost);
        return modelMapper.map(savedPost, PostDTO.class);
    }
}
