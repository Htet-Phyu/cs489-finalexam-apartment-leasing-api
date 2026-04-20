package com.aspd.finalexam.leasing_management_system.dto;

public record AddressDto(
        String apartmentNumber,
        String street,
        String city,
        String state,
        String zipCode
) {
}
