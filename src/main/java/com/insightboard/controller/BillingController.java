package com.insightboard.controller;

import com.insightboard.dto.BillingResponse;
import com.insightboard.entity.SubscriptionPlan;
import com.insightboard.service.BillingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/billing")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class BillingController {

    private final BillingService billingService;

    @GetMapping
    public ResponseEntity<BillingResponse> getBilling(Authentication authentication) {
        BillingResponse billing = billingService.getBilling(authentication);
        return ResponseEntity.ok(billing);
    }

    @PostMapping("/update-plan")
    public ResponseEntity<BillingResponse> updatePlan(
            Authentication authentication,
            @RequestBody UpdatePlanRequest request) {
        BillingResponse billing = billingService.updatePlan(authentication, request.plan());
        return ResponseEntity.ok(billing);
    }

    public record UpdatePlanRequest(SubscriptionPlan plan) {}
}
