package com.insightboard.dto;

import java.math.BigDecimal;
import java.util.List;

public record AnalyticsResponse(
    List<RevenueData> revenue,
    List<UserGrowthData> users,
    List<SubscriptionData> subscriptions,
    BigDecimal totalRevenue,
    Long totalUsers,
    Double conversionRate
) {}
