package com.insightboard.dto;

import java.math.BigDecimal;

public record RevenueData(
        String month,
        BigDecimal value
) {
}
