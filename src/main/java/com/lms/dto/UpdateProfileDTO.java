package com.lms.dto;

import org.springframework.web.multipart.MultipartFile;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateProfileDTO {
	
	private Long id;
	private MultipartFile profileImage;

}
