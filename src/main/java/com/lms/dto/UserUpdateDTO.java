package com.lms.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserUpdateDTO {
	private Long id;
	private String phone;
	private String fullName;
}
