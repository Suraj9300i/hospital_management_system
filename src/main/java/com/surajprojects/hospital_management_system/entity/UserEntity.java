package com.surajprojects.hospital_management_system.entity;

import com.surajprojects.hospital_management_system.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "users",uniqueConstraints = {
        @UniqueConstraint(
                name = "users_email",
                columnNames = "email"
        ),
        @UniqueConstraint(
                name = "users_mobile_number",
                columnNames = "mobileNumber"
        ),
})
@Getter
@Setter
@NoArgsConstructor
public class UserEntity extends AuditableEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    private Long mobileNumber;

    private Integer age;

    @Enumerated(EnumType.STRING)
    private Role role;
}
