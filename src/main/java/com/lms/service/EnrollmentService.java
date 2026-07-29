package com.lms.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.lms.entities.Course;
import com.lms.entities.Enrollment;
import com.lms.entities.User;
import com.lms.repository.CourseRepository;
import com.lms.repository.EnrollmentRepository;
import com.lms.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EnrollmentService {
	private final EnrollmentRepository enrollmentRepo;
	private final UserRepository userRepo;
	private final CourseRepository courseRepo;
	
	public void enroll(
	        Long userId,
	        Long courseId) {

	    User user =
	            userRepo.findById(userId)
	                    .orElseThrow();

	    Course course =
	            courseRepo.findById(courseId)
	                    .orElseThrow();

	    Enrollment enrollment =
	            new Enrollment();

	    enrollment.setStudent(user);
	    enrollment.setCourse(course);
	    enrollment.setCreatedAt(
	            LocalDateTime.now());

	    enrollmentRepo.save(enrollment);
	}
	
	public String removeEnroll(Long studentId, Long courseId) {
		Enrollment enroll =
	            enrollmentRepo.findByStudentIdAndCourseId(studentId, courseId);
		enrollmentRepo.deleteById(enroll.getId());
		return "removed course successfully";
	}
	
	public List<Enrollment> enrolledCourses(Long id){
		return enrollmentRepo.findByStudentId(id);
	}
	
	public Integer countEnrolledStudents(Long id) {
		return enrollmentRepo.countByCourseInstructorId(id);
	}
	
	
}
