package com.lms.service;

import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.lms.dto.ChapterRequest;
import com.lms.entities.Chapter;
import com.lms.entities.Course;
import com.lms.repository.ChapterRepository;
import com.lms.repository.CourseRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ChapterService {

	private final ChapterRepository chapterRepo;
	private final CourseRepository courseRepository;
    private final CloudinaryService cloudinaryService;
	public List<Chapter> getChapterByCourseId(Long courseId){
		return chapterRepo.findByCourseId(courseId);
	}
	
	public void createChapter(
	        List<ChapterRequest> chapters,
	        List<MultipartFile> videos
	) throws IOException {

	    for(int i=0;i<chapters.size();i++){

	        ChapterRequest dto = chapters.get(i);

	        MultipartFile video = videos.get(i);

	        String url = cloudinaryService.uploadFile(video);

	        Course course = courseRepository.findById(dto.getCourseId())
	                .orElseThrow();

	        Chapter chapter = new Chapter();

	        chapter.setTitle(dto.getTitle());
	        chapter.setDescription(dto.getDescription());
	        chapter.setNotes(dto.getNotes());
	        chapter.setDuration(dto.getDuration());
	        chapter.setChapterOrder(dto.getChapterOrder());
	        chapter.setPreview(dto.getPreview());

	        chapter.setVideoUrl(url);

	        chapter.setCourse(course);

	        chapterRepo.save(chapter);
	    }
	}
	
	public String editChapter(Chapter ch) {
		Chapter c = chapterRepo.findById(ch.getId()).orElseThrow();
		c.setCourse(ch.getCourse());
		c.setDescription(ch.getDescription());
		c.setTitle(ch.getTitle());
		c.setDuration(ch.getDuration());
		c.setNotes(ch.getNotes());
		c.setChapterOrder(ch.getChapterOrder());
		chapterRepo.save(c);
		return "Chapter Updated";
	}
	
	
	
	public String deleteChapter(Long id) {
		chapterRepo.deleteById(id);
		return "Chapter Deleted";
	}
	
	public String createSingleChapter(
	        ChapterRequest request,
	        MultipartFile video
	) throws IOException {

	    Course course = courseRepository
	            .findById(request.getCourseId())
	            .orElseThrow();

	    String videoUrl = cloudinaryService.uploadFile(video);

	    Chapter chapter = new Chapter();

	    chapter.setTitle(request.getTitle());
	    chapter.setDescription(request.getDescription());
	    chapter.setNotes(request.getNotes());
	    chapter.setDuration(request.getDuration());
	    chapter.setChapterOrder(request.getChapterOrder());
	    chapter.setPreview(request.getPreview());

	    chapter.setVideoUrl(videoUrl);

	    chapter.setCourse(course);

	    chapterRepo.save(chapter);

	    return "Success";
	}
	
	
	
}
