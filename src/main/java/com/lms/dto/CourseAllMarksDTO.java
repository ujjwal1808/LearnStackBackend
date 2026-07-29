package com.lms.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CourseAllMarksDTO {

	private Long courseId;
	private Long userId;
	private Long marksObtained;
	private Long totalMarks;
}
