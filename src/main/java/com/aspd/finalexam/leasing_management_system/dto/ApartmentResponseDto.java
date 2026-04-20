package com.aspd.finalexam.leasing_management_system.dto;

public record ApartmentResponseDto(
        Integer apartmentId,
        String apartmentNumber,
        String propertyName,
        Integer floorNo,
        Integer size,
        Integer numberOfRooms,
        AddressDto address
) {
}
