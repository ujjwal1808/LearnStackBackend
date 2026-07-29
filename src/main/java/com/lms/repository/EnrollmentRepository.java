package com.lms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lms.entities.Course;
import com.lms.entities.Enrollment;
import com.lms.entities.User;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
	
//	Optional<Enrollment> deleteByCourseId(Long courseId);
	Enrollment findByStudentIdAndCourseId(Long studentId, Long courseId);
	
	List<Enrollment> findByStudentId(Long studentId);
	
	Integer countByCourseId(Long courseId);
	
	Integer countByCourseInstructorId(Long instructorId);
	
	boolean existsByStudentIdAndCourseId(
	        Long userId, Long courseId
	);
	
}
