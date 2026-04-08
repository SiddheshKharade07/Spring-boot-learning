package com.hnkharade.harshad.securityApp.services;

import com.hnkharade.harshad.securityApp.dto.SubscriptionPlanDto;
import com.hnkharade.harshad.securityApp.entities.SubscriptionPlan;
import com.hnkharade.harshad.securityApp.exceptions.ResourceNotFound;
import com.hnkharade.harshad.securityApp.repositories.SubscriptionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.util.ReflectionUtils;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SubscriptionPlanService {

    private final SubscriptionRepository subscriptionRepository;
    private final ModelMapper modelMapper;

    public SubscriptionPlanDto getSubscriptionByName(String name) {
        SubscriptionPlan plan = subscriptionRepository.findByName(name).orElseThrow(() -> new ResourceNotFound("Plan with name: " + name + " does not exist"));
        return modelMapper.map(plan, SubscriptionPlanDto.class);
    }



    public List<SubscriptionPlanDto> getAllSubscriptionPlans() {
        List<SubscriptionPlan> plans = subscriptionRepository.findAll();
        return plans.stream()
                .map(subscriptionPlan -> modelMapper.map(subscriptionPlan, SubscriptionPlanDto.class))
                .collect(Collectors.toList());
    }

    public SubscriptionPlanDto CreateSubscriptionPlan(SubscriptionPlanDto subscriptionPlanDto)  {
        if(subscriptionRepository.existsByName(subscriptionPlanDto.getName())) {
            throw new IllegalArgumentException("plan with name " + subscriptionPlanDto.getName() + " already exist");
        }

        SubscriptionPlan plan = subscriptionRepository.save(modelMapper.map(subscriptionPlanDto, SubscriptionPlan.class));


        plan = subscriptionRepository.save(plan);
        return modelMapper.map(plan, SubscriptionPlanDto.class);

    }

    public Boolean deleteSubscriptionPlan(String name) {
        SubscriptionPlan plan = subscriptionRepository.findByName(name).orElseThrow(() -> new ResourceNotFound("plan with name " + name + " not found"));
        subscriptionRepository.delete(plan);
        return true;
    }

    public SubscriptionPlanDto updateSubscriptionPlanPartially(String name, Map<String, Object> updates) {

        SubscriptionPlan plan = subscriptionRepository.findByName(name).orElseThrow(() -> new ResourceNotFound("plan with name " + name + " not found"));

        updates.forEach((field, value) -> {
            Field fieldToBeUpdated = ReflectionUtils.getRequiredField(SubscriptionPlan.class, field);
            fieldToBeUpdated.setAccessible(true);
            try {
                fieldToBeUpdated.set(plan, value);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        });

        return modelMapper.map(subscriptionRepository.save(plan), SubscriptionPlanDto.class);
    }
}

