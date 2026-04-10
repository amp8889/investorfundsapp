package com.skillstorm.projectone.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.skillstorm.projectone.models.Fund;
import com.skillstorm.projectone.repositories.FundRepository;

import jakarta.transaction.Transactional;

@Service
public class FundService {





    private final FundRepository repository;


    public FundService(FundRepository repository){
        this.repository = repository;
    }
    
    public List<Fund> getAllFunds(){
        return repository.findAll();
    }

    public Fund getFundById(int id){
        Optional<Fund> fund = repository.findById(id);
        if (fund.isPresent())
            return fund.get();
        return null;
    }



    public List<Fund> getFundByName(String name){
        List<Fund> funds = repository.findByFundNameContainingIgnoreCase(name);
        if (funds.isEmpty())
            return null;
        return funds;
    }



    public Fund createFund(Fund fund){
        return repository.save(fund);
    }


    @Transactional
    public Fund updateFund(Integer id, Fund fund){
        fund.setFund_id(id);
        return repository.save(fund);
    }





    
    public boolean deleteFund(int id) {
        if(getFundById(id) == null){
            return false;
        }
        repository.deleteById(id);
        return true;
    }
}
