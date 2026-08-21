package com.example.education.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ExamRequestDTO {

    @NotNull(message = "Course ID is required")
    private Long courseId;

    @NotBlank(message = "Exam name is required")
    private String name;

    @NotNull(message = "Exam date is required")
    @FutureOrPresent(message = "Exam date must be today or in the future")
    private LocalDate examDate;

    public ExamRequestDTO() {
    }

    public ExamRequestDTO(Long courseId, String name, LocalDate examDate) {
        this.courseId = courseId;
        this.name = name;
        this.examDate = examDate;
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