package com.hnkharade.harshad.securityApp.utils;

import com.hnkharade.harshad.securityApp.dto.PostDTO;
import com.hnkharade.harshad.securityApp.entities.User;
import com.hnkharade.harshad.securityApp.services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PostSecurity {

    private final PostService postService;
    public boolean isOwnerOfPost(Long postId) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        PostDTO post = postService.getPostById(postId);
        return post.getPostAuthor().getId().equals(user.getId());
    }
}
