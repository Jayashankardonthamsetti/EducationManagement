package com.example.education.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.education.dto.ExamRequestDTO;
import com.example.education.dto.ExamResponseDTO;
import com.example.education.entity.Exam;
import com.example.education.exception.ExamNotFoundException;
import com.example.education.repository.ExamRepository;

@Service
public class ExamService {

    private final ExamRepository examRepository;

    public ExamService(ExamRepository examRepository) {
        this.examRepository = examRepository;
    }

    public ExamResponseDTO createExam(ExamRequestDTO examDTO) {

        Exam exam = new Exam();

        exam.setCourseId(examDTO.getCourseId());
        exam.setName(examDTO.getName());
        exam.setExamDate(examDTO.getExamDate());

        Exam savedExam = examRepository.save(exam);

        return convertToResponseDTO(savedExam);
    }

    public List<ExamResponseDTO> getAllExams() {

        return examRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    public ExamResponseDTO getExamById(Long id) {

        Exam exam = examRepository.findById(id)
                .orElseThrow(() ->
                        new ExamNotFoundException(
                                "Exam not found with id: " + id));

        return convertToResponseDTO(exam);
    }

    public ExamResponseDTO updateExam(
            Long id,
            ExamRequestDTO examDTO) {

        Exam exam = examRepository.findById(id)
                .orElseThrow(() ->
                        new ExamNotFoundException(
                                "Exam not found with id: " + id));

        exam.setCourseId(examDTO.getCourseId());
        exam.setName(examDTO.getName());
        exam.setExamDate(examDTO.getExamDate());

        Exam updatedExam = examRepository.save(exam);

        return convertToResponseDTO(updatedExam);
    }

    public void deleteExam(Long id) {

        Exam exam = examRepository.findById(id)
                .orElseThrow(() ->
                        new ExamNotFoundException(
                                "Exam not found with id: " + id));

        examRepository.delete(exam);
    }

    private ExamResponseDTO convertToResponseDTO(Exam exam) {

        return new ExamResponseDTO(
                exam.getId(),
                exam.getCourseId(),
                exam.getName(),
                exam.getExamDate()
        );
    }
}