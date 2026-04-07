package com.hnkharade.harshad.securityApp.services;

import com.hnkharade.harshad.securityApp.dto.PostDTO;
import com.hnkharade.harshad.securityApp.entities.PostEntity;
import com.hnkharade.harshad.securityApp.entities.User;
import com.hnkharade.harshad.securityApp.repositories.PostRepository;
import com.hnkharade.harshad.securityApp.exceptions.ResourceNotFound;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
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
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        log.info("User {}", user.getName());
        PostEntity postEntity = postRepository.findById(id).orElseThrow(() -> new ResourceNotFound("Post not found with ID: " + id));
        return modelMapper.map(postEntity, PostDTO.class);
    }

    @Override
    @Transactional
    public PostDTO createNewPost(PostDTO inputPost) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        PostEntity savedPost = postRepository.save(modelMapper.map(inputPost, PostEntity.class));
        savedPost.setPostAuthor(user);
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
