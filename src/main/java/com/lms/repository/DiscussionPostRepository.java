package com.lms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lms.entities.DiscussionPost;

public interface DiscussionPostRepository extends JpaRepository<DiscussionPost, Long>{
	
	List<DiscussionPost> findByCourseId(Long courseId);

}
