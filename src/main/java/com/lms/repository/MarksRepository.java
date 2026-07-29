package com.lms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.lms.dto.CourseAllMarksDTO;
import com.lms.dto.AssessmentMarksDTO;
import com.lms.entities.Marks;


@Repository
public interface MarksRepository extends JpaRepository<Marks, Long>{
	
	@Query("""
		       SELECT new com.lms.dto.AssessmentMarksDTO(
        SUM(m.marksObtained),
        m.student.id,
        m.course.id,
        COUNT(m)
    )
		       FROM Marks m
		       WHERE m.student.id = :studentId
		       and 
		       m.course.id = :courseId
		       GROUP BY m.student.id, m.course.id
		       """)
	List<AssessmentMarksDTO> findByStudentIdAndCourseId(Long studentId, Long courseId);
	
	Optional<Marks> findByStudentIdAndAssessmentId(Long userID, Long AssessmentID);
	
	@Query("""
		    SELECT new com.lms.dto.CourseAllMarksDTO(
	        m.course.id,
	        SUM(m.marksObtained),
	        m.student.id,
	        COUNT(m)
	    )
	    FROM Marks m
	    WHERE m.student.id = :studentId
	    GROUP BY m.course.id, m.student.id
	    """)
	List<CourseAllMarksDTO> getCourseWiseResult(Long userId);
	void deleteByAssessmentId(Long assessmentId);
	

}
