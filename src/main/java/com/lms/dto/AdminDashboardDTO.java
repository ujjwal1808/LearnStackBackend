package com.lms.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AdminDashboardDTO {
	
	private Integer students;
	private Integer instructors;
	private Long courses;
	private Long enrollments;
	

}
