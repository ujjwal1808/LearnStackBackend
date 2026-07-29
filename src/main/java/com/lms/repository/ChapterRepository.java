package com.lms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lms.entities.Chapter;

public interface ChapterRepository extends JpaRepository<Chapter, Long> {
	List<Chapter> findByCourseId(Long id);
	Integer countByCourseId(Long courseId);
}
