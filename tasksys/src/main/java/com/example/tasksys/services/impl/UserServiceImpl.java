package com.example.tasksys.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.tasksys.dtos.CreateUserRequest;
import com.example.tasksys.entities.User;
import com.example.tasksys.entities.enums.Role;
import com.example.tasksys.repositories.UserRepository;
import com.example.tasksys.services.UserService;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User createUser(CreateUserRequest createUserRequest) {
        User user = new User();
        user.setFirstName(createUserRequest.getFirstName());
        user.setLastName(createUserRequest.getLastName());
        user.setEmail(createUserRequest.getEmail());
        user.setUsername(createUserRequest.getUsername());

        String hashedPassword = passwordEncoder.encode(createUserRequest.getPassword());

        user.setPassword(hashedPassword);
        user.setRole(Role.USER); // Default role for a new user
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}