package com.lms.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lms.dto.AdminDashboardDTO;
import com.lms.dto.AdminUserDTO;
import com.lms.entities.Role;
import com.lms.service.AdminService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {
	
	private final AdminService adminService;
	
	
	@GetMapping("/dashboard")
	private AdminDashboardDTO getByRole() {
		
		AdminDashboardDTO dto = new AdminDashboardDTO();
		dto.setStudents(adminService.CountUserByRole(Role.STUDENT));
		dto.setInstructors(adminService.CountUserByRole(Role.INSTRUCTOR));
		dto.setCourses(adminService.CountCourse());
		dto.setEnrollments(adminService.CountEnrollment());
		
		return dto;
		
	}
	
	@GetMapping("/instructors")
	private ResponseEntity<?> getInstructor() {
		return ResponseEntity.ok(adminService.getInstructor());
	}
	
	@GetMapping("/students")
	private ResponseEntity<?> getStudents() {
		return ResponseEntity.ok(adminService.getStudents());
	}
	
	@GetMapping("/courses")
	private ResponseEntity<?> getCourse(){
		return ResponseEntity.ok(adminService.getAllCourses());
	}
	
	@GetMapping("/enrolled-students/{courseid}")
	private Integer getEnrolledStudentByCourse(@PathVariable Long courseid) {
		return adminService.countEnrollmentByCourseId(courseid);
	}
	
	@GetMapping("/total-chapter/{courseid}")
	private Integer getChapterByCourseId(@PathVariable Long courseid) {
		return adminService.countChapterByCourseId(courseid);
	}
	
	@GetMapping("/all/category")
	private ResponseEntity<?> getCategory(){
		System.out.println("in controller");
		return ResponseEntity.ok(adminService.getCategoryList());
	}
	
	@GetMapping("/revenue")
	private Long getRevenue() {
		return adminService.getRevenue();
	}
	

}
