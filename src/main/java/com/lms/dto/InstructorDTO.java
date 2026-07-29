package com.lms.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InstructorDTO {
	
	private Long id;
	
	private String skills;
    
    private String bio;
    
    private Long experience;
    
    private String phone;

}
