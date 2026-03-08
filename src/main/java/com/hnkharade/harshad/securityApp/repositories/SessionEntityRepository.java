package com.hnkharade.harshad.securityApp.repositories;

import com.hnkharade.harshad.securityApp.entities.SessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SessionEntityRepository extends JpaRepository<SessionEntity, Long> {

    Optional<SessionEntity> findByUserId(Long userId);

    Optional<SessionEntity> findByToken(String token);

    void deleteByUserId(Long userId);
}