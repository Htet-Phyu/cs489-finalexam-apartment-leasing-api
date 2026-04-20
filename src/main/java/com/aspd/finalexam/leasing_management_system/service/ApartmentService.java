package com.aspd.finalexam.leasing_management_system.service;

import com.aspd.finalexam.leasing_management_system.dto.AddressDto;
import com.aspd.finalexam.leasing_management_system.dto.ApartmentResponseDto;
import com.aspd.finalexam.leasing_management_system.model.Address;
import com.aspd.finalexam.leasing_management_system.model.Apartment;
import com.aspd.finalexam.leasing_management_system.repository.ApartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApartmentService {

    private final ApartmentRepository apartmentRepository;

    public ApartmentService(ApartmentRepository apartmentRepository) {
        this.apartmentRepository = apartmentRepository;
    }

    public List<ApartmentResponseDto> getApartmentsByState(String state) {
        return apartmentRepository.findByAddressStateIgnoreCaseOrderByPropertyNameAscSizeAsc(state)
                .stream()
                .map(this::toApartmentResponseDto)
                .toList();
    }

    private ApartmentResponseDto toApartmentResponseDto(Apartment apartment) {
        return new ApartmentResponseDto(
                apartment.getApartmentId(),
                apartment.getApartmentNumber(),
                apartment.getPropertyName(),
                apartment.getFloorNo(),
                apartment.getSize(),
                apartment.getNumberOfRooms(),
                toAddressDto(apartment.getAddress())
        );
    }

    private AddressDto toAddressDto(Address address) {
        return new AddressDto(
                address.getApartmentNumber(),
                address.getStreet(),
                address.getCity(),
                address.getState(),
                address.getZipCode()
        );
    }
}
