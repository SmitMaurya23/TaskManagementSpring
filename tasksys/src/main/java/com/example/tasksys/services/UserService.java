package com.example.tasksys.services;

import java.util.List;

import com.example.tasksys.dtos.CreateUserRequest;
import com.example.tasksys.entities.User;

public interface UserService {
    User createUser(CreateUserRequest user);

    List<User> getAllUsers();
}
