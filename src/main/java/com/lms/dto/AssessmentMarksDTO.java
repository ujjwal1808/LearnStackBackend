package com.lms.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AssessmentMarksDTO {
	private Long marksObtained;
	private Long courseID;
	private Long userID;
	private Long totalMarks;
}
