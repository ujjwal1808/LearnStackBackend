package com.lms.dto;

import java.time.LocalDateTime;

import com.lms.entities.Role;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AdminUserDTO {

    private Long id;

    private String fullName;

    private String email;
    
    private Role role;

    private String phone;

    private String profileImage;

    private Boolean active;

    private LocalDateTime createdAt;
    
    private String skills;
    
    private String bio;
    
    private Long experience;
}
