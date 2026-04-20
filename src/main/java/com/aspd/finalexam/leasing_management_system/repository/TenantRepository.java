package com.aspd.finalexam.leasing_management_system.repository;

import com.aspd.finalexam.leasing_management_system.model.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TenantRepository extends JpaRepository<Tenant, Long> {
}
