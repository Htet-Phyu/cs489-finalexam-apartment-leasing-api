package com.aspd.finalexam.leasing_management_system.controller;

import com.aspd.finalexam.leasing_management_system.dto.ApartmentResponseDto;
import com.aspd.finalexam.leasing_management_system.service.ApartmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/apartments")
@Tag(name = "Apartments API")
public class ApartmentController {

    private final ApartmentService apartmentService;

    public ApartmentController(ApartmentService apartmentService) {
        this.apartmentService = apartmentService;
    }

    @GetMapping
    @Operation(summary = "Get apartments by state",
            description = "Returns apartments for a given state sorted by propertyName ASC and size ASC, including full address.")
    public List<ApartmentResponseDto> getApartmentsByState(@RequestParam String state) {
        return apartmentService.getApartmentsByState(state);
    }
}
