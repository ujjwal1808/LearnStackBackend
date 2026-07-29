package com.lms.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.lms.dto.CourseAllMarksDTO;
import com.lms.dto.AssessmentMarksDTO;
import com.lms.dto.AssessmentSubmitDTO;
import com.lms.entities.Assessment;
import com.lms.entities.Course;
import com.lms.entities.Marks;
import com.lms.entities.User;
import com.lms.repository.AssessmentRepository;
import com.lms.repository.CourseRepository;
import com.lms.repository.MarksRepository;
import com.lms.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MarksService {
	
	private final MarksRepository marksRepo;
	private final AssessmentRepository assessmentRepo;
	private final UserRepository userRepo;
	private final CourseRepository courseRepo;
	
	public void submitQuestion(AssessmentSubmitDTO assessmentSubmitDTO) {
		Assessment assessment = assessmentRepo.findById(assessmentSubmitDTO.getAssessmentId()).orElseThrow();
		String correctAns = assessment.getCorrectAnswer();
		String selectedAns = assessmentSubmitDTO.getSelectedAnswer();
		User user = userRepo.findById(assessmentSubmitDTO.getUserId()).orElseThrow();
		Course course = courseRepo.findById(
		        assessmentSubmitDTO.getCourseId())
		        .orElseThrow();

		
		Marks m =
	            marksRepo.findByStudentIdAndAssessmentId(
	            		assessmentSubmitDTO.getUserId(),
	            		assessmentSubmitDTO.getAssessmentId())
	                    .orElse(null);

	    if (m == null) {
	        m = new Marks();
	        m.setStudent(user);
	        m.setAssessment(assessment);
	        m.setCourse(course);
	    }
		m.setSelected_answer(selectedAns);
		
		
		if(correctAns.equals(selectedAns)) {
			m.setMarksObtained(1);
		}else {
			m.setMarksObtained(0);
		}
		
		m.setAttemptDate(LocalDateTime.now());
		marksRepo.save(m);
		
	}
	
	public List<AssessmentMarksDTO> ShowMarks(Long id, Long courseId) {
		
		List<AssessmentMarksDTO> marks = marksRepo.findByStudentIdAndCourseId(id, courseId);
		return marks;
		
	}
	
	public List<CourseAllMarksDTO> getAllMarksOfCourse(Long id){
		
		List<CourseAllMarksDTO> lstOfMarks = marksRepo.getCourseWiseResult(id);
		return lstOfMarks;
		
	}

}
