package com.aspd.finalexam.leasing_management_system.controller;

import com.aspd.finalexam.leasing_management_system.dto.LeaseCreateRequestDto;
import com.aspd.finalexam.leasing_management_system.dto.LeaseResponseDto;
import com.aspd.finalexam.leasing_management_system.service.LeaseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/leases")
@Tag(name = "Leases API")
public class LeaseController {

    private final LeaseService leaseService;

    public LeaseController(LeaseService leaseService) {
        this.leaseService = leaseService;
    }

    @GetMapping
    @Operation(summary = "Get all leases",
            description = "Returns all leases sorted by leaseNumber ASC with nested apartment and tenant details.")
    public List<LeaseResponseDto> getAllLeases() {
        return leaseService.getAllLeases();
    }

    @PostMapping("/apartments/{apartmentId}/tenants/{tenantId}")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Create lease for apartment and tenant")
    public LeaseResponseDto createLease(
            @PathVariable Integer apartmentId,
            @PathVariable Long tenantId,
            @Valid @RequestBody LeaseCreateRequestDto request
    ) {
        return leaseService.createLease(apartmentId, tenantId, request);
    }
}
