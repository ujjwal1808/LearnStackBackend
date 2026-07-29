package com.lms.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lms.dto.AssessmentCreateDTO;
import com.lms.dto.AssessmentUpdateDTO;
import com.lms.entities.Assessment;
import com.lms.service.AssessmentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/assessment")
public class AssessmentController {

	private final AssessmentService assessmentService;
	
	  @GetMapping("/list")
	    public ResponseEntity<?> getAllAssessments() {
	        return ResponseEntity.ok(assessmentService.getAllAssessment());
	    }
	 
	    // ------------------------------------------------------------------
	    // GET assessments by course  (used by student quiz page too)
	    // ------------------------------------------------------------------
	    @GetMapping("/get/{courseId}")
	    public ResponseEntity<?> getAssessmentByCourseId(@PathVariable Long courseId) {
	        return ResponseEntity.ok(assessmentService.getAssessmentByCourseId(courseId));
	    }
	 
	    // ------------------------------------------------------------------
	    // POST create one assessment question
	    //
	    // Called by BOTH buttons on the frontend:
	    //   "Save & Add More" → POST here, frontend clears form and stays
	    //   "Save"            → POST here, frontend redirects after 200 OK
	    //
	    // The frontend decides what to do next; the backend always just saves.
	    // ------------------------------------------------------------------
	    @PostMapping("/create")
	    public ResponseEntity<Assessment> createAssessment(@RequestBody AssessmentCreateDTO dto) {
	    	System.out.println(dto);
	        Assessment saved = assessmentService.createAssessment(dto);
	        System.out.println(saved);
	        return ResponseEntity.ok(saved);
	    }
	 
	    // ------------------------------------------------------------------
	    // PUT update one assessment question
	    // ------------------------------------------------------------------
	    @PutMapping("/update/{assessmentId}")
	    public ResponseEntity<AssessmentUpdateDTO> updateAssessment(
	            @PathVariable Long assessmentId,
	            @RequestBody AssessmentUpdateDTO dto) {
	 
	        return ResponseEntity.ok(assessmentService.updateAssessment(assessmentId, dto));
	    }
	 
	    // ------------------------------------------------------------------
	    // DELETE one assessment question
	    // ------------------------------------------------------------------
	    @DeleteMapping("/delete/{id}")
	    public ResponseEntity<String> deleteAssessment(@PathVariable Long id) {
	        return ResponseEntity.ok(assessmentService.deleteAssessment(id));
	    }
	
	
	
}
