package com.hnkharade.harshad.securityApp.dto;

import com.hnkharade.harshad.securityApp.entities.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PostDTO {
    private Long id;
    private String title;
    private String description;

    private UserDto postAuthor;
}
