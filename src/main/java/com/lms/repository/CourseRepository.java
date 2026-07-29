package com.lms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.lms.dto.AdminCategoryDTO;
import com.lms.entities.Course;

public interface CourseRepository extends JpaRepository<Course, Long>{
	Optional<Course> findById(Long id);
	List<Course> findByInstructorId(Long id);
	Integer countByInstructorId(Long id);
	
	@Query("Select new com.lms.dto.AdminCategoryDTO(c.category,COUNT(c.category)) from Course c group by c.category")
	List<AdminCategoryDTO> findAllCategory();
	
}
