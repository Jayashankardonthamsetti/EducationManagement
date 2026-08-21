package com.example.education.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.education.dto.ExamRequestDTO;
import com.example.education.dto.ExamResponseDTO;
import com.example.education.service.ExamService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/exams")
@Tag(
    name = "Exam Controller",
    description = "APIs for managing exams"
)
public class ExamController {

    private final ExamService examService;

    public ExamController(ExamService examService) {
        this.examService = examService;
    }

    @Operation(
        summary = "Create an exam",
        description = "Creates a new exam"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Exam created successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid exam data"
        )
    })
    @PostMapping
    public ResponseEntity<ExamResponseDTO> createExam(
            @Valid @RequestBody ExamRequestDTO examDTO) {

        ExamResponseDTO savedExam =
                examService.createExam(examDTO);

        return ResponseEntity.status(201).body(savedExam);
    }

    @Operation(
        summary = "Get all exams",
        description = "Returns all exams"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Exams retrieved successfully"
        )
    })
    @GetMapping
    public ResponseEntity<List<ExamResponseDTO>> getAllExams() {

        List<ExamResponseDTO> exams =
                examService.getAllExams();

        return ResponseEntity.ok(exams);
    }

    @Operation(
        summary = "Get exam by ID",
        description = "Returns an exam using the exam ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Exam found successfully"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Exam not found"
        )
    })
    @GetMapping("/{id}")
    public ResponseEntity<ExamResponseDTO> getExamById(
            @PathVariable Long id) {

        ExamResponseDTO exam =
                examService.getExamById(id);

        return ResponseEntity.ok(exam);
    }

    @Operation(
        summary = "Update an exam",
        description = "Updates an existing exam"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Exam updated successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid exam data"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Exam not found"
        )
    })
    @PutMapping("/{id}")
    public ResponseEntity<ExamResponseDTO> updateExam(
            @PathVariable Long id,
            @Valid @RequestBody ExamRequestDTO examDTO) {

        ExamResponseDTO updatedExam =
                examService.updateExam(id, examDTO);

        return ResponseEntity.ok(updatedExam);
    }

    @Operation(
        summary = "Delete an exam",
        description = "Deletes an exam using the exam ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "204",
            description = "Exam deleted successfully"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Exam not found"
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExam(
            @PathVariable Long id) {

        examService.deleteExam(id);

        return ResponseEntity.noContent().build();
    }
}