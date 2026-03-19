package com.sih.backend.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sih.backend.model.User;
import com.sih.backend.repository.UserRepository;

@Service
public class UserService {
//updated
    @Autowired
    private UserRepository repo;

    // Register
    public User register(User user) {
        return repo.save(user);
    }

    // Login
    public User login(String email, String password) {
        Optional<User> userOpt = repo.findByEmail(email);

        if (userOpt.isPresent()) {
            User user = userOpt.get();

            if (user.getPassword().equals(password)) {
                return user;
            }
        }

        return null;
    }
}