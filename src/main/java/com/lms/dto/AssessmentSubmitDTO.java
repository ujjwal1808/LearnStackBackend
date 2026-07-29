package com.lms.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class AssessmentSubmitDTO {
	
	private Long assessmentId;
	private Long userId;
	private Long courseId;
	private String selectedAnswer;
	private String correctAnswer;
	

}
