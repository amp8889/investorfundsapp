package com.skillstorm.projectone.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skillstorm.projectone.models.Investor;

@Repository
public interface InvestorRepository extends JpaRepository<Investor, Integer> {





}
