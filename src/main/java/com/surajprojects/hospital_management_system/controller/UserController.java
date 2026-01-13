package com.surajprojects.hospital_management_system.controller;

import com.surajprojects.hospital_management_system.config.ApiResponse;
import com.surajprojects.hospital_management_system.dto.UserRequestDto;
import com.surajprojects.hospital_management_system.dto.UserResponseDto;
import com.surajprojects.hospital_management_system.service.UserService;
import com.surajprojects.hospital_management_system.service.UserServiceImplementation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponseDto>> addUser(@Valid @RequestBody UserRequestDto user){
        System.out.println("controller -> add user");
        UserResponseDto savedUser = userService.addUser(user);
        System.out.println("controller -> returning response");
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("User Created Successfully", savedUser));
    }

    @PatchMapping
    public void updateUser(){

    }

    @GetMapping
    public void getUser(){

    }

    @DeleteMapping
    public void deleteUser(){

    }
}
