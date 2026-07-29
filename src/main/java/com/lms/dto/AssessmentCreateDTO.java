package com.lms.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * DTO for creating a single Assessment question.
 * The frontend sends courseId so the backend can look up
 * the Course entity — no raw entity in the request body.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class AssessmentCreateDTO {

    private Long courseId;          // which course this question belongs to

    private String question;

    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;

    private String correctAnswer;   // must match one of: "A", "B", "C", "D"
}
