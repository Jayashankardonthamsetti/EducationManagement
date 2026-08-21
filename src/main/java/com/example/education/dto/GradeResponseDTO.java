package com.example.education.dto;

public class GradeResponseDTO {

    private Long id;
    private Long studentId;
    private Long examId;
    private Double marks;
    private String grade;

    public GradeResponseDTO() {
    }

    public GradeResponseDTO(
            Long id,
            Long studentId,
            Long examId,
            Double marks,
            String grade) {

        this.id = id;
        this.studentId = studentId;
        this.examId = examId;
        this.marks = marks;
        this.grade = grade;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public Long getExamId() {
        return examId;
    }

    public void setExamId(Long examId) {
        this.examId = examId;
    }

    public Double getMarks() {
        return marks;
    }

    public void setMarks(Double marks) {
        this.marks = marks;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}