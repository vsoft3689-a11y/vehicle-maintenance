package com.vehicle.maintenance.service;

import com.vehicle.maintenance.model.User;
import com.vehicle.maintenance.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Get all users (for admin)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Get single user
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    // Register new user
    public User registerUser(User user) {
        return userRepository.save(user);
    }

    // Login validation
    public User login(String email, String password) {
        return userRepository.findByEmailAndPassword(email, password).orElse(null);
    }

    // Find by email
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    // Delete user
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
