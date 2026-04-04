package com.hnkharade.harshad.securityApp.services;

import com.hnkharade.harshad.securityApp.entities.Session;
import com.hnkharade.harshad.securityApp.entities.User;
import com.hnkharade.harshad.securityApp.repositories.SessionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class SessionService {

    private final SessionRepository sessionRepository;
    private final int SESSION_LIMIT = 2;

    public void generateNewSession(User user, String refreshToken) {
        List<Session> sessions = sessionRepository.findByUser(user);
        if(sessions.size() == SESSION_LIMIT) {
            sessions.sort(Comparator.comparing(session -> session.getLastUsedAt()));

            Session leastRecentlyUsedSession = sessions.getFirst();
            sessionRepository.delete(leastRecentlyUsedSession);
        }

        Session newSession = Session.builder()
                .user(user)
                .refreshToken(refreshToken)
                .build();

        sessionRepository.save(newSession);
    }

    public void validateSession(String refreshToken) {
        Session session = sessionRepository.findByRefreshToken(refreshToken).orElseThrow(() -> new SessionAuthenticationException("session not found"));
        session.setLastUsedAt(LocalDateTime.now());
    }

    public void deleteSessionByRefreshToken(String refreshToken) {
        Session session = sessionRepository.findByRefreshToken(refreshToken).orElseThrow(() -> new SessionAuthenticationException("session not found"));
        sessionRepository.delete(session);
    }
}
