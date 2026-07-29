package com.lms.service;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.lms.dto.CourseEditDTO;
import com.lms.entities.Course;
import com.lms.repository.CourseRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CourseService {
	
	private final CourseRepository courseRepository;
	private final CloudinaryService cloudinaryService;
	
	
	//create course
	public Course CreateCourse(Course course) {
		
//		String thumbnailUrl = cloudinaryService.uploadFile();
		
		return courseRepository.save(course);
	}
	
	public String AddThumbnail(MultipartFile courseThumbnail, Long courseId) {
		String thumbnailUrl = cloudinaryService.uploadFile(courseThumbnail);
		Course course = courseRepository.findById(courseId).orElseThrow();
		course.setThumbnail(thumbnailUrl);
		courseRepository.save(course);
		return "Added Course Thumbnail";
	}
	
	//delete course
	public String DeleteCourse(Long courseId) {
		courseRepository.deleteById(courseId);
		return "Course Deleted successfully";
	}
	
	//get all courses list
	public List<Course> getAllCourses() {
		return courseRepository.findAll();
	}
	
	//get course by id
	public Course getCourseById(Long courseId) {
		System.out.println(courseId);
		Course c = courseRepository.findById(courseId).orElseThrow();
		System.out.println(c);
		return c;
	}
	
	//update course
	public String updateCourse(CourseEditDTO course) {
		Course c = courseRepository.findById(course.getId()).orElseThrow();
		
		c.setDescription(course.getDescription());
		c.setPrice(course.getPrice());
		c.setTitle(course.getTitle());
		c.setCategory(course.getCategory());
		//private String category;
		c.setLevel(course.getLevel());
	   // private String level;
		c.setDuration(course.getDuration());
	    //private Integer duration;
		c.setStatus(course.getStatus());
	   // private String status;
		
		courseRepository.save(c);
		return "Course Updated Successfully";
	}
	
	public List<Course> getCourseByInstructorId(Long id){
		return courseRepository.findByInstructorId(id);
	}
	
	public Integer getCourseCount(Long id) {
		return courseRepository.countByInstructorId(id);
	}

}
