package com.lms.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ChapterRequest {

    private String title;
    private String description;
    private String notes;
    private Integer duration;
    private Integer chapterOrder;
    private Boolean preview;
    private Long courseId;

    // getters setters
}