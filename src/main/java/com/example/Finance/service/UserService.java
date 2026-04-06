package com.example.Finance.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Finance.entity.User;
import com.example.Finance.exception.ResourceNotFoundException;
import com.example.Finance.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public User createUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepo.save(user);
    }

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public User updateUser(Long id, User user) {

        User existing = userRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        existing.setName(user.getName());
        existing.setRole(user.getRole());
        existing.setStatus(user.getStatus())
        ;

        return userRepo.save(existing);
    }
}