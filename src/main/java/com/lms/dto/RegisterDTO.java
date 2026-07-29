package com.lms.dto;

import com.lms.entities.Role;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterDTO {

    private String fullName;

    private String email;

    private String password;
    
    private String phone;

    private Role role;

}
