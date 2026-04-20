package com.aspd.finalexam.leasing_management_system.dto;

public record ApartmentSummaryDto(
        Integer apartmentId,
        String apartmentNumber,
        String propertyName,
        Integer floorNo,
        Integer size,
        Integer numberOfRooms,
        AddressDto address
) {
}
