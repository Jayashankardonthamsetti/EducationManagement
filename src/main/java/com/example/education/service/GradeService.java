package com.example.education.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.education.dto.GradeRequestDTO;
import com.example.education.dto.GradeResponseDTO;
import com.example.education.entity.Grade;
import com.example.education.exception.GradeNotFoundException;
import com.example.education.repository.GradeRepository;

@Service
public class GradeService {

    private final GradeRepository gradeRepository;

    public GradeService(GradeRepository gradeRepository) {
        this.gradeRepository = gradeRepository;
    }

    public GradeResponseDTO createGrade(GradeRequestDTO gradeDTO) {

        Grade grade = new Grade();

        grade.setStudentId(gradeDTO.getStudentId());
        grade.setExamId(gradeDTO.getExamId());
        grade.setMarks(gradeDTO.getMarks());
        grade.setGrade(gradeDTO.getGrade());

        Grade savedGrade = gradeRepository.save(grade);

        return convertToResponseDTO(savedGrade);
    }

    public List<GradeResponseDTO> getAllGrades() {

        return gradeRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    public GradeResponseDTO getGradeById(Long id) {

        Grade grade = gradeRepository.findById(id)
                .orElseThrow(() ->
                        new GradeNotFoundException(
                                "Grade not found with id: " + id));

        return convertToResponseDTO(grade);
    }

    public GradeResponseDTO updateGrade(
            Long id,
            GradeRequestDTO gradeDTO) {

        Grade grade = gradeRepository.findById(id)
                .orElseThrow(() ->
                        new GradeNotFoundException(
                                "Grade not found with id: " + id));

        grade.setStudentId(gradeDTO.getStudentId());
        grade.setExamId(gradeDTO.getExamId());
        grade.setMarks(gradeDTO.getMarks());
        grade.setGrade(gradeDTO.getGrade());

        Grade updatedGrade = gradeRepository.save(grade);

        return convertToResponseDTO(updatedGrade);
    }

    public void deleteGrade(Long id) {

        Grade grade = gradeRepository.findById(id)
                .orElseThrow(() ->
                        new GradeNotFoundException(
                                "Grade not found with id: " + id));

        gradeRepository.delete(grade);
    }

    private GradeResponseDTO convertToResponseDTO(Grade grade) {

        return new GradeResponseDTO(
                grade.getId(),
                grade.getStudentId(),
                grade.getExamId(),
                grade.getMarks(),
                grade.getGrade()
        );
    }
}