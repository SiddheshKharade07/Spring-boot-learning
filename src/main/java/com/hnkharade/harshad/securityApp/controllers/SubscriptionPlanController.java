package com.hnkharade.harshad.securityApp.controllers;

import com.hnkharade.harshad.securityApp.dto.SubscriptionPlanDto;
import com.hnkharade.harshad.securityApp.services.SubscriptionPlanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/plans")
@RequiredArgsConstructor
public class SubscriptionPlanController {

    private final SubscriptionPlanService subscriptionPlanService;

    @GetMapping
    public ResponseEntity<List<SubscriptionPlanDto>> getAllPlans() {
        return ResponseEntity.ok(subscriptionPlanService.getAllSubscriptionPlans());
    }

    @GetMapping("/{name}")
    public ResponseEntity<SubscriptionPlanDto> getSubscriptionPlan(@PathVariable String name) {
        return ResponseEntity.ok(subscriptionPlanService.getSubscriptionByName(name));
    }

    @Secured({"ROLE_ADMIN"})
    @PatchMapping("/{name}")
    public ResponseEntity<SubscriptionPlanDto> updateSubscriptionPlan(@PathVariable String name, @RequestBody @Valid Map<String, Object> updates) {
        return ResponseEntity.ok(subscriptionPlanService.updateSubscriptionPlanPartially(name, updates));
    }

    @Secured({"ROLE_ADMIN"})
    @PostMapping()
    public ResponseEntity<SubscriptionPlanDto> createNewSubscriptionPlan(@RequestBody SubscriptionPlanDto plan) {
        return ResponseEntity.ok(subscriptionPlanService.CreateSubscriptionPlan(plan));
    }

    @Secured({"ROLE_ADMIN"})
    @DeleteMapping("/{name}")
    public ResponseEntity<Boolean> deleteSubscriptionPlan(@PathVariable String name) {
        return ResponseEntity.ok(subscriptionPlanService.deleteSubscriptionPlan(name));
    }
}
