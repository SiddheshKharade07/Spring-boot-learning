package com.hnkharade.harshad.securityApp.controllers;

import com.hnkharade.harshad.securityApp.dto.UserSubscriptionDto;
import com.hnkharade.harshad.securityApp.services.UserSubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Secured("ROLE_USER")
@RestController
@RequiredArgsConstructor
@RequestMapping("/subscribe")
public class UserSubscriptionController {
    final private UserSubscriptionService userSubscriptionService;

    @PostMapping("/{planId}")
    public ResponseEntity<UserSubscriptionDto> subscribeUser(@PathVariable Long planId) {
        return ResponseEntity.ok(userSubscriptionService.subscribeUser(planId));
    }

    @GetMapping()
    public ResponseEntity<List<UserSubscriptionDto>> getActiveSubscription() {
        return ResponseEntity.ok(userSubscriptionService.getActiveSubscription());
    }

}
