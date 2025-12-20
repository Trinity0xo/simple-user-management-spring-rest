package com.example.usermanagement.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.usermanagement.dto.user.CreateUserDto;
import com.example.usermanagement.dto.user.UpdateUserDto;
import com.example.usermanagement.exception.custom.ConflictException;
import com.example.usermanagement.exception.custom.NotFoundException;
import com.example.usermanagement.mapper.UserMapper;
import com.example.usermanagement.model.User;
import com.example.usermanagement.service.UserService;

@Service
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public List<User> findAll() {
        return this.userMapper.findAll();
    }

    @Override
    public User findById(String userId) {
        User user = this.userMapper.findById(userId);
        if (user == null) {
            throw new NotFoundException("user not found");
        }
        return user;
    }

    @Override
    public User create(CreateUserDto createUserDto) {
        User existUser = this.userMapper.findByEmail(createUserDto.getEmail());
        if (existUser != null) {
            throw new ConflictException("user already exists with email: " + createUserDto.getEmail());
        }

        User newUser = new User();
        newUser.setName(createUserDto.getName());
        newUser.setEmail(createUserDto.getEmail());

        this.userMapper.insert(newUser);

        return this.userMapper.findByEmail(newUser.getEmail());
    }

    @Override
    public User update(String userId, UpdateUserDto updateUserDto) {
        User existingUser = this.userMapper.findById(userId);
        if (existingUser == null) {
            throw new NotFoundException("user not found");
        }

        User userWithSameEmail = this.userMapper.findByEmail(updateUserDto.getEmail());
        if (userWithSameEmail != null &&
                !userWithSameEmail.getId().equals(userId)) {

            throw new ConflictException(
                    "user already exists with email: " + updateUserDto.getEmail());
        }

        existingUser.setName(updateUserDto.getName());
        existingUser.setEmail(updateUserDto.getEmail());

        this.userMapper.update(existingUser);

        return this.userMapper.findByEmail(existingUser.getEmail());
    }

    @Override
    public void deleteById(String userId) {
        this.userMapper.delete(userId);
    }
}
