package com.lms.entities;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(uniqueConstraints = {
        @UniqueConstraint(columnNames = {"student_id", "course_id"})
    })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Enrollment {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate enrollmentDate;

    private Double progress;

    private Boolean completed;

    private LocalDate completedDate;
    
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name="student_id")
    private User student;
    
    @ManyToOne
    @JoinColumn(name="course_id")
    private Course course;
}
