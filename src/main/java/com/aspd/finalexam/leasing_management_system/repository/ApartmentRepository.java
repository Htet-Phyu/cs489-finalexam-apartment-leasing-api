package com.aspd.finalexam.leasing_management_system.repository;

import com.aspd.finalexam.leasing_management_system.model.Apartment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApartmentRepository extends JpaRepository<Apartment, Integer> {

    List<Apartment> findByAddressStateIgnoreCaseOrderByPropertyNameAscSizeAsc(String state);
}
