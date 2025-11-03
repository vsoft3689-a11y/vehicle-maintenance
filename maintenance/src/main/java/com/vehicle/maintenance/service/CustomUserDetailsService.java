package com.vehicle.maintenance.service;

import com.vehicle.maintenance.model.User;
import com.vehicle.maintenance.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // ✅ use Optional to handle nulls properly
        Optional<User> optionalUser = userRepository.findByEmail(username);

        User user = optionalUser.orElseThrow(() ->
                new UsernameNotFoundException("User not found with email: " + username));

        // ✅ return Spring Security User object (username, password, authorities)
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();
    }
}
