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

import com.example.education.dto.GradeRequestDTO;
import com.example.education.dto.GradeResponseDTO;
import com.example.education.service.GradeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/grades")
@Tag(
    name = "Grade Controller",
    description = "APIs for managing grades"
)
public class GradeController {

    private final GradeService gradeService;

    public GradeController(GradeService gradeService) {
        this.gradeService = gradeService;
    }

    @Operation(
        summary = "Create a grade",
        description = "Creates a new grade"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Grade created successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid grade data"
        )
    })
    @PostMapping
    public ResponseEntity<GradeResponseDTO> createGrade(
            @Valid @RequestBody GradeRequestDTO gradeDTO) {

        GradeResponseDTO savedGrade =
                gradeService.createGrade(gradeDTO);

        return ResponseEntity.status(201).body(savedGrade);
    }

    @Operation(
        summary = "Get all grades",
        description = "Returns all grades"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Grades retrieved successfully"
        )
    })
    @GetMapping
    public ResponseEntity<List<GradeResponseDTO>> getAllGrades() {

        List<GradeResponseDTO> grades =
                gradeService.getAllGrades();

        return ResponseEntity.ok(grades);
    }

    @Operation(
        summary = "Get grade by ID",
        description = "Returns a grade using the grade ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Grade found successfully"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Grade not found"
        )
    })
    @GetMapping("/{id}")
    public ResponseEntity<GradeResponseDTO> getGradeById(
            @PathVariable Long id) {

        GradeResponseDTO grade =
                gradeService.getGradeById(id);

        return ResponseEntity.ok(grade);
    }

    @Operation(
        summary = "Update a grade",
        description = "Updates an existing grade"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Grade updated successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid grade data"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Grade not found"
        )
    })
    @PutMapping("/{id}")
    public ResponseEntity<GradeResponseDTO> updateGrade(
            @PathVariable Long id,
            @Valid @RequestBody GradeRequestDTO gradeDTO) {

        GradeResponseDTO updatedGrade =
                gradeService.updateGrade(id, gradeDTO);

        return ResponseEntity.ok(updatedGrade);
    }

    @Operation(
        summary = "Delete a grade",
        description = "Deletes a grade using the grade ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "204",
            description = "Grade deleted successfully"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Grade not found"
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrade(
            @PathVariable Long id) {

        gradeService.deleteGrade(id);

        return ResponseEntity.noContent().build();
    }
}