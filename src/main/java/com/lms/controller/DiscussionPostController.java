package com.lms.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lms.entities.DiscussionPost;
import com.lms.service.DiscussionPostService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/discussion")
public class DiscussionPostController {
	private final DiscussionPostService discussionPostService;
	
	@PostMapping("/send")
	public ResponseEntity<?> sendDiscussion(@RequestBody DiscussionPost discussionPost){
		System.out.println(discussionPost);
		return ResponseEntity.ok(discussionPostService.sendDiscussionPost(discussionPost));
	}
	@GetMapping("/all/discussions/{courseId}")
	public ResponseEntity<?> showAllDiscussion(@PathVariable Long courseId){
//		System.out.println(course);
		return ResponseEntity.ok(discussionPostService.retrieveAllPostsWithCourseID(courseId));
	}
	
	
}
