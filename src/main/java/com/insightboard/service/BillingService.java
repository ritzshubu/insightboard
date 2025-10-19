package com.insightboard.service;

import com.insightboard.dto.BillingResponse;
import com.insightboard.dto.TransactionResponse;
import com.insightboard.entity.SubscriptionPlan;
import com.insightboard.entity.SubscriptionStatus;
import com.insightboard.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BillingService {

    public BillingResponse getBilling(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        
        // Mock data - in a real application, this would come from database queries
        List<TransactionResponse> transactions = List.of(
            new TransactionResponse(1L, "Pro Plan - Monthly", new BigDecimal("99.99"), "Completed", LocalDateTime.now().minusDays(30)),
            new TransactionResponse(2L, "Pro Plan - Monthly", new BigDecimal("99.99"), "Completed", LocalDateTime.now().minusDays(60)),
            new TransactionResponse(3L, "Pro Plan - Monthly", new BigDecimal("99.99"), "Completed", LocalDateTime.now().minusDays(90))
        );

        return new BillingResponse(
            SubscriptionPlan.PRO,
            LocalDateTime.now().plusDays(15),
            new BigDecimal("99.99"),
            SubscriptionStatus.ACTIVE,
            transactions
        );
    }

    public BillingResponse updatePlan(Authentication authentication, SubscriptionPlan plan) {
        User user = (User) authentication.getPrincipal();
        
        // Mock implementation - in a real application, this would update the database
        BigDecimal amount = switch (plan) {
            case BASIC -> new BigDecimal("29.99");
            case PRO -> new BigDecimal("99.99");
            case ENTERPRISE -> new BigDecimal("299.99");
        };

        List<TransactionResponse> transactions = List.of(
            new TransactionResponse(1L, plan.name() + " Plan - Monthly", amount, "Completed", LocalDateTime.now())
        );

        return new BillingResponse(
            plan,
            LocalDateTime.now().plusDays(30),
            amount,
            SubscriptionStatus.ACTIVE,
            transactions
        );
    }
}
