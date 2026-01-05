package com.example.usermanagement.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.usermanagement.dto.response.RestApiResponse;
import com.example.usermanagement.dto.user.CreateUserDto;
import com.example.usermanagement.dto.user.UpdateUserDto;
import com.example.usermanagement.model.User;
import com.example.usermanagement.service.UserService;
import com.example.usermanagement.util.ResponseUtil;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("")
    public ResponseEntity<RestApiResponse<List<User>>> getAllUsers() {
        List<User> users = this.userService.findAll();
        return ResponseEntity.ok(ResponseUtil.success(users, "All users fetched successfully"));
    }

    @GetMapping("{userId}")
    public ResponseEntity<RestApiResponse<User>> getUser(@PathVariable String userId) {
        User user = this.userService.findById(userId);
        return ResponseEntity.ok(ResponseUtil.success(user, "User fetched successfully"));
    }

    @PostMapping("")
    public ResponseEntity<RestApiResponse<User>> createUser(
            @Valid @RequestBody CreateUserDto createUserDto) {
        User user = this.userService.create(createUserDto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ResponseUtil.success(user, "create new user successfully"));
    }

    @PutMapping("{userId}")
    public ResponseEntity<RestApiResponse<User>> updateUser(@PathVariable String userId,
            @Valid @RequestBody UpdateUserDto updateUserDto) {
        User user = this.userService.update(userId, updateUserDto);

        return ResponseEntity.status(HttpStatus.OK)
                .body(ResponseUtil.success(user, "update user successfully"));
    }

    @DeleteMapping("{userId}")
    public ResponseEntity<RestApiResponse<Void>> deleteUser(@PathVariable String userId) {
        this.userService.deleteById(userId);
        return ResponseEntity.ok(ResponseUtil.success(null, "User deleted successfully"));
    }

}
