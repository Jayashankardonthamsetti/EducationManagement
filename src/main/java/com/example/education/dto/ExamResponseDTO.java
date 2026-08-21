package com.example.education.dto;

import java.time.LocalDate;

public class ExamResponseDTO {

    private Long id;
    private Long courseId;
    private String name;
    private LocalDate examDate;

    public ExamResponseDTO() {
    }

    public ExamResponseDTO(
            Long id,
            Long courseId,
            String name,
            LocalDate examDate) {

        this.id = id;
        this.courseId = courseId;
        this.name = name;
        this.examDate = examDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public void setExamDate(LocalDate examDate) {
        this.examDate = examDate;
    }
}