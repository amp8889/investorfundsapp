package com.skillstorm.projectone.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skillstorm.projectone.models.Fund;

@Repository
public interface FundRepository extends JpaRepository<Fund, Integer> {

    //https://docs.spring.io/spring-data/jpa/reference/repositories/query-keywords-reference.html

    List<Fund> findByFundNameContainingIgnoreCase(String fundName);
    // Optional<List<Fund>> findByType(String type);
    // Optional<List<Fund>> findByStatus(String status);

    // List<Fund> findByFundTypeContainingIgnoreCase(String fundType); //maybe change to direct search
    // List<Fund> findByFundStatus(String fundType);
}
