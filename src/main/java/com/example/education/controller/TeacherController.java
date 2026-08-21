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

import com.example.education.dto.TeacherRequestDTO;
import com.example.education.dto.TeacherResponseDTO;
import com.example.education.service.TeacherService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/teachers")
@Tag(
    name = "Teacher Controller",
    description = "APIs for managing teachers"
)
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @Operation(
        summary = "Create a teacher",
        description = "Creates a new teacher"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Teacher created successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid teacher data"
        )
    })
    @PostMapping
    public ResponseEntity<TeacherResponseDTO> createTeacher(
            @Valid @RequestBody TeacherRequestDTO teacherDTO) {

        TeacherResponseDTO savedTeacher =
                teacherService.createTeacher(teacherDTO);

        return ResponseEntity.status(201).body(savedTeacher);
    }

    @Operation(
        summary = "Get all teachers",
        description = "Returns all teachers"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Teachers retrieved successfully"
        )
    })
    @GetMapping
    public ResponseEntity<List<TeacherResponseDTO>> getAllTeachers() {

        List<TeacherResponseDTO> teachers =
                teacherService.getAllTeachers();

        return ResponseEntity.ok(teachers);
    }

    @Operation(
        summary = "Get teacher by ID",
        description = "Returns a teacher using the teacher ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Teacher found successfully"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Teacher not found"
        )
    })
    @GetMapping("/{id}")
    public ResponseEntity<TeacherResponseDTO> getTeacherById(
            @PathVariable Long id) {

        TeacherResponseDTO teacher =
                teacherService.getTeacherById(id);

        return ResponseEntity.ok(teacher);
    }

    @Operation(
        summary = "Update a teacher",
        description = "Updates an existing teacher using the teacher ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Teacher updated successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid teacher data"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Teacher not found"
        )
    })
    @PutMapping("/{id}")
    public ResponseEntity<TeacherResponseDTO> updateTeacher(
            @PathVariable Long id,
            @Valid @RequestBody TeacherRequestDTO teacherDTO) {

        TeacherResponseDTO updatedTeacher =
                teacherService.updateTeacher(id, teacherDTO);

        return ResponseEntity.ok(updatedTeacher);
    }

    @Operation(
        summary = "Delete a teacher",
        description = "Deletes a teacher using the teacher ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "204",
            description = "Teacher deleted successfully"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Teacher not found"
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeacher(
            @PathVariable Long id) {

        teacherService.deleteTeacher(id);

        return ResponseEntity.noContent().build();
    }
}