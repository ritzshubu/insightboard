package com.insightboard.service;

import com.insightboard.dto.AnalyticsResponse;
import com.insightboard.dto.RevenueData;
import com.insightboard.dto.SubscriptionData;
import com.insightboard.dto.UserGrowthData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    public AnalyticsResponse getAnalytics() {
        // Mock data - in a real application, this would come from database queries
        List<RevenueData> revenue = List.of(
            new RevenueData("Jan", new BigDecimal("12000")),
            new RevenueData("Feb", new BigDecimal("15000")),
            new RevenueData("Mar", new BigDecimal("18000")),
            new RevenueData("Apr", new BigDecimal("22000")),
            new RevenueData("May", new BigDecimal("25000")),
            new RevenueData("Jun", new BigDecimal("28000"))
        );

        List<UserGrowthData> users = List.of(
            new UserGrowthData("Jan", 120L),
            new UserGrowthData("Feb", 150L),
            new UserGrowthData("Mar", 180L),
            new UserGrowthData("Apr", 220L),
            new UserGrowthData("May", 250L),
            new UserGrowthData("Jun", 280L)
        );

        List<SubscriptionData> subscriptions = List.of(
            new SubscriptionData("Basic", 45L, "#3b82f6"),
            new SubscriptionData("Pro", 35L, "#10b981"),
            new SubscriptionData("Enterprise", 20L, "#f59e0b")
        );

        return new AnalyticsResponse(
            revenue,
            users,
            subscriptions,
            new BigDecimal("125000"),
            2847L,
            3.2
        );
    }
}
