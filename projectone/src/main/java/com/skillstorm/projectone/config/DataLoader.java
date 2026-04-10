package com.skillstorm.projectone.config;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.skillstorm.projectone.enums.AllocationStatus;
import com.skillstorm.projectone.enums.FundStatus;
import com.skillstorm.projectone.enums.FundType;
import com.skillstorm.projectone.enums.InvestorType;
import com.skillstorm.projectone.enums.RiskTolerance;
import com.skillstorm.projectone.enums.UserRole;
import com.skillstorm.projectone.models.Allocation;
import com.skillstorm.projectone.models.Fund;
import com.skillstorm.projectone.models.Investor;
import com.skillstorm.projectone.models.User;
import com.skillstorm.projectone.repositories.AllocationRepository;
import com.skillstorm.projectone.repositories.FundRepository;
import com.skillstorm.projectone.repositories.InvestorRepository;
import com.skillstorm.projectone.repositories.UserRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(
        UserRepository userRepo,
        InvestorRepository investorRepo,
        FundRepository fundRepo,
        AllocationRepository allocationRepo
    ) {
        return args -> {

            if (userRepo.count() > 0) return;

            Investor i1 = new Investor();
            i1.setInvestor_type(InvestorType.INSTITUTIONAL);
            i1.setCountry("USA");
            i1.setRisk_tolerance(RiskTolerance.CONSERVATIVE);
            i1.setTotal_invested(250000);
            i1.setJoinedWhen(LocalDateTime.now());

            Investor i2 = new Investor();
            i2.setInvestor_type(InvestorType.ACCREDITED);
            i2.setCountry("Canada");
            i2.setRisk_tolerance(RiskTolerance.MODERATE);
            i2.setTotal_invested(75000);
            i2.setJoinedWhen(LocalDateTime.now());

            List<Investor> savedInvestors = investorRepo.saveAll(List.of(i1, i2));
            Investor savedI1 = savedInvestors.get(0);
            Investor savedI2 = savedInvestors.get(1);

            User u1 = new User();
            u1.setInvestor(savedI1);
            u1.setFirstName("John");
            u1.setLastName("Doe");
            u1.setUserEmail("admin@gmail.com");
            u1.setPassword("password");
            u1.setUserRole(UserRole.ADMIN);

            User u2 = new User();
            u2.setInvestor(savedI2);
            u2.setFirstName("Sarah");
            u2.setLastName("Miller");
            u2.setUserEmail("user@gmail.com");
            u2.setPassword("password");
            u2.setUserRole(UserRole.USER);

            userRepo.saveAll(List.of(u1, u2));

            // --- Funds ---
            Fund f1 = new Fund();
            f1.setFund_name("Global Equity Fund");
            f1.setFundType(FundType.HEDGE_FUND);
            f1.setTargetCapital(1_000_000);
            f1.setCurrencyCode("USD");
            f1.setFundStatus(FundStatus.OPEN);
            f1.setCreatedAt(LocalDateTime.now());

            Fund f2 = new Fund();
            f2.setFund_name("Fixed Income Fund");
            f2.setFundType(FundType.ETF);
            f2.setTargetCapital(500_000);
            f2.setCurrencyCode("USD");
            f2.setFundStatus(FundStatus.OPEN);
            f2.setCreatedAt(LocalDateTime.now());

            Fund f3 = new Fund();
            f3.setFund_name("Emerging Markets Fund");
            f3.setFundType(FundType.MUTUAL_FUND);
            f3.setTargetCapital(2_000_000);
            f3.setCurrencyCode("EUR");
            f3.setFundStatus(FundStatus.OPEN);
            f3.setCreatedAt(LocalDateTime.now());

            List<Fund> savedFunds = fundRepo.saveAll(List.of(f1, f2, f3));
            Fund savedF1 = savedFunds.get(0);
            Fund savedF2 = savedFunds.get(1);
            Fund savedF3 = savedFunds.get(2);

            // --- Allocations ---
            Allocation a1 = new Allocation();
            a1.setInvestor(savedI1);
            a1.setFund(savedF1);
            a1.setCommitedCapital(50000);
            a1.setAllocationStatus(AllocationStatus.ACTIVE);
            a1.setAllocationDate(LocalDate.now());
            a1.setUpdatedAt(LocalTime.now());

            Allocation a2 = new Allocation();
            a2.setInvestor(savedI1);
            a2.setFund(savedF2);
            a2.setCommitedCapital(30000);
            a2.setAllocationStatus(AllocationStatus.ACTIVE);
            a2.setAllocationDate(LocalDate.now().minusDays(10));
            a2.setUpdatedAt(LocalTime.now());

            Allocation a3 = new Allocation();
            a3.setInvestor(savedI2);
            a3.setFund(savedF2);
            a3.setCommitedCapital(25000);
            a3.setAllocationStatus(AllocationStatus.PENDING);
            a3.setAllocationDate(LocalDate.now().minusDays(5));
            a3.setUpdatedAt(LocalTime.now());

            Allocation a4 = new Allocation();
            a4.setInvestor(savedI2);
            a4.setFund(savedF3);
            a4.setCommitedCapital(15000);
            a4.setAllocationStatus(AllocationStatus.PENDING);
            a4.setAllocationDate(LocalDate.now().minusDays(2));
            a4.setUpdatedAt(LocalTime.now());

            allocationRepo.saveAll(List.of(a1, a2, a3, a4));
        };
    }
}