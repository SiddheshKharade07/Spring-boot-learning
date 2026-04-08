package com.hnkharade.harshad.securityApp.services;

import com.hnkharade.harshad.securityApp.dto.SubscriptionPlanDto;
import com.hnkharade.harshad.securityApp.dto.UserSubscriptionDto;
import com.hnkharade.harshad.securityApp.entities.SubscriptionPlan;
import com.hnkharade.harshad.securityApp.entities.User;
import com.hnkharade.harshad.securityApp.entities.UserSubscription;
import com.hnkharade.harshad.securityApp.exceptions.ResourceNotFound;
import com.hnkharade.harshad.securityApp.repositories.SubscriptionRepository;
import com.hnkharade.harshad.securityApp.repositories.UserSubscriptionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class UserSubscriptionService {

    final private UserSubscriptionRepository userSubscriptionRepository;
    final private SubscriptionRepository subscriptionRepository;
    final private ModelMapper modelMapper;

    public UserSubscriptionDto subscribeUser(Long planId) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        SubscriptionPlan plan = subscriptionRepository.findById(planId).orElseThrow(() -> new ResourceNotFound("plan with id " + planId + " not found"));

        if(!plan.getActive()) {
            throw new IllegalArgumentException("plan is not active");
        }

        UserSubscription userSubscription = UserSubscription.builder()
                .user(user)
                .subscriptionPlan(plan)
                .startDate(LocalDate.now())
                .endsDate(LocalDate.now().plusDays(plan.getDurationInDays()))
                .active(plan.getActive())
                .build();

        userSubscription = userSubscriptionRepository.save(userSubscription);
        return modelMapper.map(userSubscription, UserSubscriptionDto.class);
    }

    public List<UserSubscriptionDto> getActiveSubscription() {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        List<UserSubscription> subscriptions = userSubscriptionRepository.findAllByUser(user);

        List<UserSubscriptionDto> userSubscriptions = subscriptions.stream().map(userSubscription -> modelMapper.map(userSubscription, UserSubscriptionDto.class)).collect(Collectors.toList());

        return userSubscriptions;
    }

}
