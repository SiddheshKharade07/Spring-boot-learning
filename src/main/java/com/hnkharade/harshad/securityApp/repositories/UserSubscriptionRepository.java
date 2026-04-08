package com.hnkharade.harshad.securityApp.repositories;

import com.hnkharade.harshad.securityApp.entities.User;
import com.hnkharade.harshad.securityApp.entities.UserSubscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserSubscriptionRepository extends JpaRepository<UserSubscription, Long> {
    List<UserSubscription> findAllByUser(User user);
}
