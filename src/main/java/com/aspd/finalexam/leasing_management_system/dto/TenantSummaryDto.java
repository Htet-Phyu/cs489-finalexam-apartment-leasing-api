package com.aspd.finalexam.leasing_management_system.dto;

public record TenantSummaryDto(
        Long tenantId,
        String firstName,
        String lastName,
        String phoneNumber,
        String email
) {
}
