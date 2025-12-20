package com.example.usermanagement.service;

import java.util.List;

import com.example.usermanagement.dto.user.CreateUserDto;
import com.example.usermanagement.dto.user.UpdateUserDto;
import com.example.usermanagement.model.User;

public interface UserService {
    List<User> findAll();

    User findById(String userId);

    User create(CreateUserDto createUser);

    User update(String userId, UpdateUserDto updateUserDto);

    void deleteById(String userId);
}
