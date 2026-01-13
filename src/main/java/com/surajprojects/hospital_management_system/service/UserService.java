package com.surajprojects.hospital_management_system.service;

import com.surajprojects.hospital_management_system.dto.UserRequestDto;
import com.surajprojects.hospital_management_system.dto.UserResponseDto;
import com.surajprojects.hospital_management_system.entity.UserEntity;

public interface UserService {
    UserResponseDto addUser(UserRequestDto user);
    void updateUser();
    void deleteUser();
    void getUser();
}
