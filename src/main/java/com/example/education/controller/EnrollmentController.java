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

import com.example.education.dto.EnrollmentRequestDTO;
import com.example.education.dto.EnrollmentResponseDTO;
import com.example.education.service.EnrollmentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/enrollments")
@Tag(
    name = "Enrollment Controller",
    description = "APIs for managing enrollments"
)
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @Operation(
        summary = "Create an enrollment",
        description = "Enrolls a student in a course"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Enrollment created successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid enrollment data"
        )
    })
    @PostMapping
    public ResponseEntity<EnrollmentResponseDTO> createEnrollment(
            @Valid @RequestBody EnrollmentRequestDTO enrollmentDTO) {

        EnrollmentResponseDTO savedEnrollment =
                enrollmentService.createEnrollment(enrollmentDTO);

        return ResponseEntity.status(201).body(savedEnrollment);
    }

    @Operation(
        summary = "Get all enrollments",
        description = "Returns all enrollments"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Enrollments retrieved successfully"
        )
    })
    @GetMapping
    public ResponseEntity<List<EnrollmentResponseDTO>> getAllEnrollments() {

        List<EnrollmentResponseDTO> enrollments =
                enrollmentService.getAllEnrollments();

        return ResponseEntity.ok(enrollments);
    }

    @Operation(
        summary = "Get enrollment by ID",
        description = "Returns an enrollment using the enrollment ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Enrollment found successfully"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Enrollment not found"
        )
    })
    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentResponseDTO> getEnrollmentById(
            @PathVariable Long id) {

        EnrollmentResponseDTO enrollment =
                enrollmentService.getEnrollmentById(id);

        return ResponseEntity.ok(enrollment);
    }

    @Operation(
        summary = "Update an enrollment",
        description = "Updates an existing enrollment"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Enrollment updated successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid enrollment data"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Enrollment not found"
        )
    })
    @PutMapping("/{id}")
    public ResponseEntity<EnrollmentResponseDTO> updateEnrollment(
            @PathVariable Long id,
            @Valid @RequestBody EnrollmentRequestDTO enrollmentDTO) {

        EnrollmentResponseDTO updatedEnrollment =
                enrollmentService.updateEnrollment(id, enrollmentDTO);

        return ResponseEntity.ok(updatedEnrollment);
    }

    @Operation(
        summary = "Delete an enrollment",
        description = "Deletes an enrollment using the enrollment ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "204",
            description = "Enrollment deleted successfully"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Enrollment not found"
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnrollment(
            @PathVariable Long id) {

        enrollmentService.deleteEnrollment(id);

        return ResponseEntity.noContent().build();
    }
}