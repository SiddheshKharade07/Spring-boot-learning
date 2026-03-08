package com.hnkharade.harshad.securityApp.dto;

import com.hnkharade.harshad.securityApp.entities.User;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SessionDto {
    private Long id;
    private User user;
    private String token;
    private LocalDateTime createdAt;
    private LocalDateTime expiredAt;
}
