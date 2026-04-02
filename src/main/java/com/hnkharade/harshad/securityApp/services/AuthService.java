package com.hnkharade.harshad.securityApp.services;

import com.hnkharade.harshad.securityApp.dto.LoginDto;
import com.hnkharade.harshad.securityApp.dto.LoginResponseDto;
import com.hnkharade.harshad.securityApp.entities.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final SessionService sessionService;
    private final JwtService jwtService;
    private final UserService userService;

    public LoginResponseDto login(LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword())
        );

        User user = (User)authentication.getPrincipal();
        String token = jwtService.generateAccessToken(user);
        LocalDateTime expiresAt = jwtService.getExpirationTime(token);

        sessionService.deleteSessionByUserId(user.getId());
        sessionService.createSession(user, token, expiresAt);
        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);

        return new LoginResponseDto(user.getId(), accessToken, refreshToken);
    }

    public LoginResponseDto refreshToken(String refreshToken) {
        Long userId = jwtService.getUserIdFromToken(refreshToken);
        User user = userService.getUserById(userId);
        String accessToken = jwtService.generateAccessToken(user);
        LocalDateTime expiresAt = jwtService.getExpirationTime(accessToken);

        sessionService.deleteSessionByUserId(user.getId());
        sessionService.createSession(user, accessToken, expiresAt);

        return new LoginResponseDto(user.getId(), accessToken, refreshToken);
    }
}
