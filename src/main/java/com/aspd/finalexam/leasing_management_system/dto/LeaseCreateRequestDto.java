package com.aspd.finalexam.leasing_management_system.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LeaseCreateRequestDto(
        @NotBlank(message = "leaseNumber is required")
        String leaseNumber,

        @NotNull(message = "startDate is required")
        LocalDate startDate,

        @NotNull(message = "endDate is required")
        LocalDate endDate,

        @NotNull(message = "monthlyRentalRate is required")
        @DecimalMin(value = "0.0", inclusive = false, message = "monthlyRentalRate must be greater than 0")
        BigDecimal monthlyRentalRate
) {
}
