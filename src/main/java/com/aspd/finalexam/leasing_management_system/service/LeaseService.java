package com.aspd.finalexam.leasing_management_system.service;

import com.aspd.finalexam.leasing_management_system.dto.AddressDto;
import com.aspd.finalexam.leasing_management_system.dto.ApartmentSummaryDto;
import com.aspd.finalexam.leasing_management_system.dto.LeaseCreateRequestDto;
import com.aspd.finalexam.leasing_management_system.dto.LeaseResponseDto;
import com.aspd.finalexam.leasing_management_system.dto.TenantSummaryDto;
import com.aspd.finalexam.leasing_management_system.model.Address;
import com.aspd.finalexam.leasing_management_system.model.Apartment;
import com.aspd.finalexam.leasing_management_system.model.Lease;
import com.aspd.finalexam.leasing_management_system.model.Tenant;
import com.aspd.finalexam.leasing_management_system.repository.ApartmentRepository;
import com.aspd.finalexam.leasing_management_system.repository.LeaseRepository;
import com.aspd.finalexam.leasing_management_system.repository.TenantRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class LeaseService {

    private final LeaseRepository leaseRepository;
    private final ApartmentRepository apartmentRepository;
    private final TenantRepository tenantRepository;

    public LeaseService(LeaseRepository leaseRepository, ApartmentRepository apartmentRepository, TenantRepository tenantRepository) {
        this.leaseRepository = leaseRepository;
        this.apartmentRepository = apartmentRepository;
        this.tenantRepository = tenantRepository;
    }

    @Transactional(readOnly = true)
    public List<LeaseResponseDto> getAllLeases() {
        return leaseRepository.findAllByOrderByLeaseNumberAsc()
                .stream()
                .map(this::toLeaseResponseDto)
                .toList();
    }

    @Transactional
    public LeaseResponseDto createLease(Integer apartmentId, Long tenantId, LeaseCreateRequestDto request) {
        if (request.endDate().isBefore(request.startDate())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "endDate must not be before startDate");
        }

        Apartment apartment = apartmentRepository.findById(apartmentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Apartment not found"));
        Tenant tenant = tenantRepository.findById(tenantId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tenant not found"));

        Lease lease = new Lease();
        lease.setLeaseNumber(request.leaseNumber());
        lease.setStartDate(request.startDate());
        lease.setEndDate(request.endDate());
        lease.setMonthlyRentalRate(request.monthlyRentalRate());
        lease.setApartment(apartment);
        lease.setTenant(tenant);

        try {
            Lease savedLease = leaseRepository.save(lease);
            return toLeaseResponseDto(savedLease);
        } catch (Exception ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Unable to create lease. Ensure leaseNumber is unique.");
        }
    }

    private LeaseResponseDto toLeaseResponseDto(Lease lease) {
        return new LeaseResponseDto(
                lease.getLeaseId(),
                lease.getLeaseNumber(),
                lease.getStartDate(),
                lease.getEndDate(),
                lease.getMonthlyRentalRate(),
                toApartmentSummaryDto(lease.getApartment()),
                toTenantSummaryDto(lease.getTenant())
        );
    }

    private ApartmentSummaryDto toApartmentSummaryDto(Apartment apartment) {
        return new ApartmentSummaryDto(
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

    private TenantSummaryDto toTenantSummaryDto(Tenant tenant) {
        return new TenantSummaryDto(
                tenant.getTenantId(),
                tenant.getFirstName(),
                tenant.getLastName(),
                tenant.getPhoneNumber(),
                tenant.getEmail()
        );
    }
}
