package com.aspd.finalexam.leasing_management_system.controller;

import com.aspd.finalexam.leasing_management_system.dto.RevenueResponseDto;
import com.aspd.finalexam.leasing_management_system.service.RevenueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/revenue")
@Tag(name = "Revenue API")
public class RevenueController {

    private final RevenueService revenueService;

    public RevenueController(RevenueService revenueService) {
        this.revenueService = revenueService;
    }

    @GetMapping
    @Operation(summary = "Get projected revenue by state",
            description = "Returns the total projected revenue from leases in the given state.")
    public RevenueResponseDto getRevenueByState(@RequestParam String state) {
        return revenueService.getRevenueByState(state);
    }
}
