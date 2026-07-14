package com.rekomendasifilm.service;

import org.springframework.stereotype.Service;

import com.rekomendasifilm.model.User;
import com.rekomendasifilm.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User login(String username, String password) {
        return userRepository.findByUsernameAndPassword(username, password)
                .orElse(null);
    }

    public boolean register(String username, String password) {
        if (userRepository.existsByUsername(username)) {
            return false;
        }

        User user = new User(username, password);
        userRepository.save(user);
        return true;
    }
}