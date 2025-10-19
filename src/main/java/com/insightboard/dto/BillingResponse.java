package com.insightboard.dto;

import com.insightboard.entity.SubscriptionPlan;
import com.insightboard.entity.SubscriptionStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record BillingResponse(
    SubscriptionPlan currentPlan,
    LocalDateTime nextBilling,
    BigDecimal amount,
    SubscriptionStatus status,
    List<TransactionResponse> transactions
) {}

