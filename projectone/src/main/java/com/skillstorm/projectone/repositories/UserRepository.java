package com.skillstorm.projectone.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skillstorm.projectone.models.Investor;
import com.skillstorm.projectone.models.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {



    User findByInvestor(Investor investor);
    User findByUserEmail(String userEmail);

}
