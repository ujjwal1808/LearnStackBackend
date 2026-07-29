package com.lms.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.lms.entities.DiscussionPost;
import com.lms.repository.DiscussionPostRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DiscussionPostService {

	private final DiscussionPostRepository discussionPostrepo;
	
	public String sendDiscussionPost(DiscussionPost post) {
		discussionPostrepo.save(post);
		
		return "Discussion Posted successfully";
		
	}
	public List<DiscussionPost> retrieveAllPostsWithCourseID(Long courseID){
		return discussionPostrepo.findByCourseId(courseID);
	}
}
