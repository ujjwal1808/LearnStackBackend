package com.lms.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CourseEditDTO {
	
	private Long id;

	private String description;
	private String title;
	private Double price;
	private String category;

    private String level;

    private Integer duration;

    private String status;
}
