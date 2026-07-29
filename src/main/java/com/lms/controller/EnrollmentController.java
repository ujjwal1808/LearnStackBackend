package com.lms.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lms.service.EnrollmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/enrollcourse")
public class EnrollmentController {
	
	private final EnrollmentService enrollmentService;
	@PostMapping("/{courseId}/enroll")
	public String enroll(
	        @PathVariable Long courseId,
	        @RequestParam Long userId) {

		enrollmentService.enroll(
	            userId,
	            courseId);

	    return "Enrollment Successful";
	}
	@DeleteMapping("/remove/{userId}/{courseId}")
	public String removeEnrollment(@PathVariable Long userId, @PathVariable Long courseId) {
		return enrollmentService.removeEnroll(userId, courseId);
	}
	@GetMapping("/enrolled-course/{studentId}")
	public ResponseEntity<?> enrolledCourses(@PathVariable Long studentId){
		return ResponseEntity.ok(enrollmentService.enrolledCourses(studentId));
	}
	
	@GetMapping("/enrolled-student/{instructorId}")
	public Integer enrolledStudents(@PathVariable Long instructorId) {
		return enrollmentService.countEnrolledStudents(instructorId);
	}
}
