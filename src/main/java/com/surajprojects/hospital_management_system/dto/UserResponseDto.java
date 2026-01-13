package com.surajprojects.hospital_management_system.dto;

import com.surajprojects.hospital_management_system.enums.Role;
import lombok.Data;

@Data
public class UserResponseDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Long mobileNumber;
    private Integer age;
    private Role role;
}
