package com.lms.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.lms.dto.AssessmentCreateDTO;
import com.lms.dto.AssessmentUpdateDTO;
import com.lms.entities.Assessment;
import com.lms.entities.Course;
import com.lms.repository.AssessmentRepository;
import com.lms.repository.CourseRepository;
import com.lms.repository.MarksRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AssessmentService {
	private final AssessmentRepository assessmentRepo;
	private final CourseRepository courseRepo; 
	private final MarksRepository marksRepo;
	private final ModelMapper modelMapper;
	
	//create assessment
	public Assessment createAssessment(AssessmentCreateDTO dto) {
		 
        Course course = courseRepo.findById(dto.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found: " + dto.getCourseId()));
 
        Assessment assessment = new Assessment();
        assessment.setCourse(course);
        assessment.setQuestion(dto.getQuestion());
        assessment.setOptionA(dto.getOptionA());
        assessment.setOptionB(dto.getOptionB());
        assessment.setOptionC(dto.getOptionC());
        assessment.setOptionD(dto.getOptionD());
        assessment.setCorrectAnswer(dto.getCorrectAnswer());
 
        return assessmentRepo.save(assessment);
    }
 
	
	//delete assessment

	@Transactional
	public String deleteAssessment(Long id) {
		marksRepo.deleteByAssessmentId(id);
		assessmentRepo.deleteById(id);
		return "Assessment deleted successfully";
	}
	
	//get all assessment
	public List<Assessment> getAllAssessment() {
		return assessmentRepo.findAll();
	}
	
	//update assessment
	public AssessmentUpdateDTO updateAssessment(Long assessmentId,AssessmentUpdateDTO assessment) {
		
		Assessment a = assessmentRepo.findById(assessmentId).orElseThrow();
		a.setCorrectAnswer(assessment.getCorrectAnswer());
		a.setQuestion(assessment.getQuestion());
		a.setOptionA(assessment.getOptionA());
		a.setOptionB(assessment.getOptionB());
		a.setOptionC(assessment.getOptionC());
		a.setOptionD(assessment.getOptionD());
		
		assessmentRepo.save(a);
		
		
		return modelMapper.map(a, AssessmentUpdateDTO.class);
		
		
	}
	
	//returns all the assessemnt by course id
	public List<Assessment> getAssessmentByCourseId(Long courseId) {
		return assessmentRepo.findByCourseId(courseId);
	}
	
	
	
	
}
