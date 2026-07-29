package com.lms.entities;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Course {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 3000)
    private String description;

    private Double price;

    private String thumbnail;

    private String category;

    private String level;

    private Integer duration;

    private String status;

    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name="instructor_id")
    private User instructor;
    
    
}
