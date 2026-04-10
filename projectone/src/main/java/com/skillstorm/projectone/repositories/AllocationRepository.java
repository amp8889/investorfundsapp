package com.skillstorm.projectone.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skillstorm.projectone.models.Allocation;
import com.skillstorm.projectone.models.Fund;
import com.skillstorm.projectone.models.Investor;


@Repository
public interface AllocationRepository extends JpaRepository<Allocation, Integer> {





    // List<Allocation> findByAllocationStatusContainingIgnoreCase(String allocationStatus);

    // List<Allocation> findByFund(Fund fund);
    // List<Allocation> findByInvestor(Investor investor);


}
