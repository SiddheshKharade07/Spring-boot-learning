package com.hnkharade.harshad.securityApp.services;

import com.hnkharade.harshad.securityApp.dto.LoginDto;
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

    public String login(LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword())
        );

        User user = (User)authentication.getPrincipal();
        String token = jwtService.generateToken(user);
        LocalDateTime expiresAt = jwtService.getExpirationTime(token);

        sessionService.deleteSessionByUserId(user.getId());
        sessionService.createSession(user, token, expiresAt);
        return jwtService.generateToken(user);
    }
}
