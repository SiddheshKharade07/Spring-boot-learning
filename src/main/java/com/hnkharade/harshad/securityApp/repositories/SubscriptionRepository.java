package com.hnkharade.harshad.securityApp.repositories;

import com.hnkharade.harshad.securityApp.dto.SubscriptionPlanDto;
import com.hnkharade.harshad.securityApp.entities.SubscriptionPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubscriptionRepository extends JpaRepository<SubscriptionPlan, Long> {
    Optional<SubscriptionPlan> findByName(String planName);

    boolean existsByName(String name);
}
