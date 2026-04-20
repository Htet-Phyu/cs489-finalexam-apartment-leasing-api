package com.aspd.finalexam.leasing_management_system.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LeaseResponseDto(
        Long leaseId,
        String leaseNumber,
        LocalDate startDate,
        LocalDate endDate,
        BigDecimal monthlyRentalRate,
        ApartmentSummaryDto apartment,
        TenantSummaryDto tenant
) {
}
