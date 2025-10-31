package com.example.ai_legal_advisor.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.ai_legal_advisor.Model.User;
import com.example.ai_legal_advisor.Repository.UserRepo;

@Service
public class UserServices {

    @Autowired
    private UserRepo userRepo;

    public User saveNewUser(User userData) throws Exception {
        if (userRepo.existsByUsername(userData.getUsername())) {
            throw new Exception("User already exists with username: " + userData.getUsername());
        }
        userData.setPassword(new BCryptPasswordEncoder().encode(userData.getPassword()));
        return userRepo.save(userData);
    }
}
