package com.lms.service;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.lms.dto.AdminCategoryDTO;
import com.lms.dto.AdminUserDTO;
import com.lms.entities.Course;
import com.lms.entities.Role;
import com.lms.entities.User;
import com.lms.repository.ChapterRepository;
import com.lms.repository.CourseRepository;
import com.lms.repository.EnrollmentRepository;
import com.lms.repository.PaymentRepository;
import com.lms.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminService {

	private final UserRepository userRepo;
	private final CourseRepository courseRepo;
	private final EnrollmentRepository enrollmentRepo;
	private final ModelMapper modelMapper;
	private final ChapterRepository chapterRepo;
	private final PaymentRepository paymentRepo;
	
	 public Integer CountUserByRole(Role role) {
	    return userRepo.countByRole(role);
	 }
	 
	 public Long CountCourse() {
		 return courseRepo.count();
	 }
	 
	 public Long CountEnrollment() {
		 return enrollmentRepo.count();
	 }
	 
	 public List<AdminUserDTO> getInstructor() {
		 List<AdminUserDTO> instructorList = new ArrayList<>();
		 List<User> insLst = userRepo.findByRole(Role.INSTRUCTOR);
		 
		 for(User u : insLst) {
			 AdminUserDTO ins =modelMapper.map(u, AdminUserDTO.class);
			 instructorList.add(ins);
		 }
		 return instructorList;
	 }
	 
	 public List<AdminUserDTO> getStudents() {
		 List<AdminUserDTO> studentList = new ArrayList<>();
		 List<User> stdLst = userRepo.findByRole(Role.STUDENT);
		 
		 for(User u : stdLst) {
			 AdminUserDTO std =modelMapper.map(u, AdminUserDTO.class);
			 studentList.add(std);
		 }
		 return studentList;
	 }
	 
	//get all courses list
		public List<Course> getAllCourses() {
			return courseRepo.findAll();
		}
		
		public Integer countEnrollmentByCourseId(Long id) {
			return enrollmentRepo.countByCourseId(id);
		}
		
		public Integer countChapterByCourseId(Long id) {
			return chapterRepo.countByCourseId(id);
		}
		
		public List<AdminCategoryDTO> getCategoryList(){
			System.out.println("in service");
			return courseRepo.findAllCategory();
		}
		
		public Long getRevenue() {
			return paymentRepo.sumByAmount();
		}
	 
	 
}
