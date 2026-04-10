package com.skillstorm.projectone.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.skillstorm.projectone.enums.UserRole;
import com.skillstorm.projectone.models.Investor;
import com.skillstorm.projectone.models.User;
import com.skillstorm.projectone.repositories.InvestorRepository;
import com.skillstorm.projectone.repositories.UserRepository;

import jakarta.transaction.Transactional;


@Service
public class InvestorService {


    @Autowired
    private UserRepository userRepository;
    private InvestorRepository repository;


    public InvestorService(InvestorRepository repository){
        this.repository = repository;
    }
    
public List<Investor> getAllInvestors() {
    List<Investor> investors = repository.findAll();
    investors.forEach(investor -> {
        User user = userRepository.findByInvestor(investor);
        if (user != null) {
            investor.setUserEmail(user.getUserEmail());
        }
    });
    return investors;
}

public Investor getInvestorById(int id) {
    Investor investor = repository.findById(id).orElse(null);
    if (investor != null) {
        User user = userRepository.findByInvestor(investor);
        if (user != null) {
            investor.setUserEmail(user.getUserEmail());
        }
    }
    return investor;
}






    public Investor createInvestor(Investor investor){
        
        Investor savedInvestor = repository.save(investor);


        User user = new User();
        user.setUserEmail(investor.getUserEmail());

        String generatedPass = investor.getUserEmail() + "555";

        user.setPassword(generatedPass);
        user.setUserRole(UserRole.USER);
        user.setInvestor(investor);
        
        userRepository.save(user);

        return savedInvestor;
    }


    @Transactional
    public Investor updateInvestor(Integer id, Investor investor){
        investor.setInvestor_id(id);
        return repository.save(investor);
    }





    
    @Transactional
    public void deleteInvestor(int id) {
        Investor investor = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Investor Not Found"));

        repository.delete(investor);


    }



}
