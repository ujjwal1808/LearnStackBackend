package com.lms.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.lms.dto.CourseEditDTO;
import com.lms.entities.Course;
import com.lms.service.CourseService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/course")
public class CourseController {
	
	private final CourseService courseService;
	
	@PostMapping("/create-course")
	public ResponseEntity<Course>  createCourse(@RequestBody Course newCourse) {
		System.out.println(newCourse);
		Course savedCourse = courseService.CreateCourse(newCourse);
		return ResponseEntity
	            .status(HttpStatus.CREATED)
	            .body(savedCourse);
	}
	
	@PutMapping("/setthumbnail/{id}")
	public String addThumbnail(@RequestParam("thumbnail") MultipartFile image, @PathVariable Long id) {
		return courseService.AddThumbnail(image, id);
	}
	
	@DeleteMapping("/delete-course/{courseId}")
	public String deleteCourse(@PathVariable Long courseId) {
		return courseService.DeleteCourse(courseId);
	}
	
	@GetMapping("/all/courses")
	public ResponseEntity<?> getAllCourses(){
		return ResponseEntity.ok(courseService.getAllCourses());
	}
	
	

	@GetMapping("/{courseId}")
	public Course getCourseById(@PathVariable Long courseId) {
		return courseService.getCourseById(courseId);
	}
	
	@PutMapping("/update/course")
	public String updateCourse(@RequestBody CourseEditDTO course) {
		return courseService.updateCourse(course);
	}
	
	@GetMapping("/instructor/{instructorid}")
	public ResponseEntity<?> getCourseByInstructorId(@PathVariable Long instructorid){
		return ResponseEntity.ok(courseService.getCourseByInstructorId(instructorid));
		
	}
	
	@GetMapping("/course/count/{id}")
	public Integer getCourseCount(@PathVariable Long id) {
		return courseService.getCourseCount(id);
	}
	
}
