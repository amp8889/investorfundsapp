package com.skillstorm.projectone.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.skillstorm.projectone.enums.AllocationStatus;
import com.skillstorm.projectone.models.Allocation;
import com.skillstorm.projectone.models.Fund;
import com.skillstorm.projectone.models.Investor;
import com.skillstorm.projectone.models.User;
import com.skillstorm.projectone.repositories.AllocationRepository;
import com.skillstorm.projectone.repositories.FundRepository;
import com.skillstorm.projectone.repositories.InvestorRepository;
import com.skillstorm.projectone.repositories.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class AllocationService {




    private final AllocationRepository repository;
    private final FundRepository fundRepository;
    private final InvestorRepository investorRepository;
    private final UserRepository userRepository;


    public AllocationService(AllocationRepository repository, FundRepository fundRepository, InvestorRepository investorRepository, UserRepository userRepository){
        this.repository = repository;
        this.fundRepository = fundRepository;
        this.investorRepository = investorRepository;
        this.userRepository = userRepository;
    }
    


    public Allocation createAllocation(Allocation allocation){
        return repository.save(allocation);
    }


    @Transactional
    public Allocation updateAllocation(Integer id, Allocation allocation){
        allocation.setId(id);
        return repository.save(allocation);
    }




    public boolean deleteAllocation(int id) {
        if(getAllocationById(id) == null){
            return false;
        }
        repository.deleteById(id);
        return true;
    }


    public List<Allocation> getAllAllocations() {
        List<Allocation> allocations = repository.findAll();
        allocations.forEach(allocation -> populateTransientFields(allocation));
        return allocations;
    }

    public Allocation getAllocationById(int id) {
        Allocation allocation = repository.findById(id).orElse(null);
        if (allocation != null) {
            populateTransientFields(allocation);
        }
        return allocation;
    }

    // Helper method to avoid repeating yourself
private void populateTransientFields(Allocation allocation) {
    if (allocation.getInvestor() != null) {
        User user = userRepository.findByInvestor(allocation.getInvestor());
        if (user != null) {
            allocation.setInvestorEmail(user.getUserEmail());
        }
        allocation.setInvestorId(allocation.getInvestor().getInvestor_id()); // add this
    }
    if (allocation.getFund() != null) {
        allocation.setFundName(allocation.getFund().getFund_name());
    }
}


    
}








