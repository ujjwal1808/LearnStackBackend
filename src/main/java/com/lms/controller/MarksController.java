package com.lms.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lms.dto.AssessmentSubmitDTO;
import com.lms.service.MarksService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/marks")
@RequiredArgsConstructor
public class MarksController {
	private final MarksService marksService;
	
	//saving answers one by one
	@PostMapping("/saving-answer")
	public String savingAnswers(@RequestBody AssessmentSubmitDTO assessmentSubmitDTO) {
		marksService.submitQuestion(assessmentSubmitDTO);
		return "Answer Submitted successfully";
	}

	//getting marks for specific user for specific course
	@GetMapping("/getmarks/{userId}/{courseId}")
	public ResponseEntity<?> getMarks(@PathVariable Long userId, @PathVariable Long courseId){
		return ResponseEntity.ok(marksService.ShowMarks(userId, courseId));
	}
	
	//getting marks for all courses for specific user
	@GetMapping("/getmarks/all/{userId}")
	public ResponseEntity<?> getAllMarks(@PathVariable Long userId){
		
		return ResponseEntity.ok(marksService.getAllMarksOfCourse(userId));
		
	}

	
}
