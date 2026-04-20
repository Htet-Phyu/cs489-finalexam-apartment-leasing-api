package com.aspd.finalexam.leasing_management_system.dto;

import java.math.BigDecimal;

public record RevenueResponseDto(
        String state,
        BigDecimal totalProjectedRevenue
) {
}
