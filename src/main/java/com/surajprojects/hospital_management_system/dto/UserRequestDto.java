package com.surajprojects.hospital_management_system.dto;

import com.surajprojects.hospital_management_system.enums.Role;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UserRequestDto {

    @NotBlank(message = "First Name is required")
    @Size(max = 50, message = "First Name can be at most 50 character")
    private String firstName;

    @NotBlank(message = "Last Name is required")
    @Size(max = 50, message = "Last Name can be at most 50 character")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotNull(message = "Phone Number is Required")
    private Long mobileNumber;

    @NotNull
    @Min(value = 18, message = "Age can be minimum 18 years old")
    @Max(value = 100, message = "Age can be maximum 100 years old")
    private Integer age;

    @NotNull
    private Role role;
}
