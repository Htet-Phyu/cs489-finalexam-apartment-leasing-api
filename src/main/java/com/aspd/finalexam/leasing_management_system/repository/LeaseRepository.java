package com.aspd.finalexam.leasing_management_system.repository;

import com.aspd.finalexam.leasing_management_system.model.Lease;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LeaseRepository extends JpaRepository<Lease, Long> {

    List<Lease> findAllByOrderByLeaseNumberAsc();

    @Query("""
            select l from Lease l
            join fetch l.apartment a
            join fetch a.address ad
            join fetch l.tenant t
            where lower(ad.state) = lower(:state)
            """)
    List<Lease> findAllByStateWithApartmentAndTenant(@Param("state") String state);
}
