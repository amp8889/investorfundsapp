package com.skillstorm.projectone.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.skillstorm.projectone.models.User;
import com.skillstorm.projectone.repositories.UserRepository;

@Service
public class UserService {

    
    private UserRepository repository;


    public UserService(UserRepository repository){
        this.repository = repository;
    }
    
    public List<User> getAllUsers(){
        return repository.findAll();
    }

    public User getUserById(int id){
        Optional<User> user = repository.findById(id);
        if (user.isPresent())
            return user.get();
        return null;
    }


    public User createUser(User user){
        return repository.save(user);
    }

public User login(String email, String password) {
    User user = repository.findByUserEmail(email);
    if (user == null) {
        return null;
    }
    if (!user.getPassword().equals(password)) {
        return null;
    }
    return user;
}

}
