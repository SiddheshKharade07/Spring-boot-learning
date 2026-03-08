package com.hnkharade.harshad.securityApp.services;

import com.hnkharade.harshad.securityApp.dto.SessionDto;
import com.hnkharade.harshad.securityApp.entities.SessionEntity;
import com.hnkharade.harshad.securityApp.exceptions.ResourceNotFound;
import com.hnkharade.harshad.securityApp.repositories.SessionEntityRepository;
import com.hnkharade.harshad.securityApp.entities.User;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class SessionService {

    private final SessionEntityRepository sessionEntityRepository;
    private final ModelMapper modelMapper;

    public SessionDto getSessionByToken(String token) {
        SessionEntity session = sessionEntityRepository.findByToken(token).orElseThrow(() -> new RuntimeException("session with token " + token + " not found"));
        return modelMapper.map(session, SessionDto.class);
    }

    public SessionDto createSession(User user, String token, LocalDateTime expiredAt) {
        SessionEntity session = SessionEntity.builder()
                .user(user)
                .token(token)
                .expiredAt(expiredAt)
                .build();

        sessionEntityRepository.save(session);

        return modelMapper.map(session, SessionDto.class);
    }

    public void deleteSessionByUserId(Long userId) {
        Optional<SessionEntity> session = sessionEntityRepository.findByUserId(userId);
        if(session.isPresent()) {
            sessionEntityRepository.deleteByUserId(userId);
        }
    }

    public SessionDto getSessionById(Long userId) {
        SessionEntity session = sessionEntityRepository.findByUserId(userId).orElseThrow(() -> new ResourceNotFound("user with id " + userId + " not found"));
        return modelMapper.map(session, SessionDto.class);
    }
}
