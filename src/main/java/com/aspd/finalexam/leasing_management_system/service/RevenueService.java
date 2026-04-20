package com.aspd.finalexam.leasing_management_system.service;

import com.aspd.finalexam.leasing_management_system.dto.RevenueResponseDto;
import com.aspd.finalexam.leasing_management_system.model.Lease;
import com.aspd.finalexam.leasing_management_system.repository.LeaseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class RevenueService {

    private final LeaseRepository leaseRepository;

    public RevenueService(LeaseRepository leaseRepository) {
        this.leaseRepository = leaseRepository;
    }

    @Transactional(readOnly = true)
    public RevenueResponseDto getRevenueByState(String state) {
        List<Lease> leasesInState = leaseRepository.findAllByStateWithApartmentAndTenant(state);

        BigDecimal totalRevenue = leasesInState.stream()
                .map(this::calculateLeaseTotalRevenue)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new RevenueResponseDto(state.toUpperCase(), totalRevenue);
    }

    private BigDecimal calculateLeaseTotalRevenue(Lease lease) {
        YearMonth start = YearMonth.from(lease.getStartDate());
        YearMonth end = YearMonth.from(lease.getEndDate());
        long months = ChronoUnit.MONTHS.between(start, end) + 1;
        return lease.getMonthlyRentalRate().multiply(BigDecimal.valueOf(months));
    }
}
