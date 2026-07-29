package com.lms.controller;

import org.springframework.http.MediaType;
import java.io.IOException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.lms.dto.ChapterRequest;
import com.lms.entities.Chapter;
import com.lms.service.ChapterService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/Chapter")
public class ChapterController {

	private final ChapterService chapterService;

	
	
	
	@PostMapping(
	        value = "/create",
	        consumes = "multipart/form-data"
	)
	public ResponseEntity<?> createChapter(

	        @RequestPart("chapters")
	        List<ChapterRequest> chapters,

	        @RequestPart("videos")
	        List<MultipartFile> videos

	) throws IOException {

	    chapterService.createChapter(chapters, videos);

	    return ResponseEntity.ok("Chapters Created Successfully");
	}
	
	@GetMapping("/all/chapters/{courseId}")
	public ResponseEntity<?> getAllChapters(@PathVariable Long courseId){
		List<Chapter> chList = chapterService.getChapterByCourseId(courseId);
		return ResponseEntity.ok(chList);		
	}
	
	@PutMapping("/edit/chapter")
	public String updateChapter(@RequestBody Chapter ch) {
		return chapterService.editChapter(ch);
	}
	
	@DeleteMapping("/delete/chapter/{id}")
	public String deleteChapter(@PathVariable Long id) {
		return chapterService.deleteChapter(id);
	}
	
	@PostMapping(
		    value="/create-single",
		    consumes = MediaType.MULTIPART_FORM_DATA_VALUE
		)
		public ResponseEntity<?> createSingleChapter(

		        @RequestPart("chapter")
		        ChapterRequest chapter,

		        @RequestPart("video")
		        MultipartFile video

		) throws IOException{

		    chapterService.createSingleChapter(chapter, video);

		    return ResponseEntity.ok("Chapter Created Successfully");
		}

}
