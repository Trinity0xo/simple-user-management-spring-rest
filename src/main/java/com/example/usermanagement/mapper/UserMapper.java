package com.example.usermanagement.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.example.usermanagement.model.User;

@Mapper
public interface UserMapper {
    List<User> findAll(String currentUser);

    User findById(String userId);

    User findByEmail(String email);

    void insert(User user);

    void update(User user);

    void delete(String userId);

    boolean existsByEmail(String email);
}
