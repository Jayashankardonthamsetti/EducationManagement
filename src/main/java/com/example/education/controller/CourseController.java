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

import com.example.education.dto.CourseRequestDTO;
import com.example.education.dto.CourseResponseDTO;
import com.example.education.service.CourseService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/courses")
@Tag(
    name = "Course Controller",
    description = "APIs for managing courses"
)
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @Operation(
        summary = "Create a course",
        description = "Creates a new course"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Course created successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid course data"
        )
    })
    @PostMapping
    public ResponseEntity<CourseResponseDTO> createCourse(
            @Valid @RequestBody CourseRequestDTO courseDTO) {

        CourseResponseDTO savedCourse =
                courseService.createCourse(courseDTO);

        return ResponseEntity.status(201).body(savedCourse);
    }

    @Operation(
        summary = "Get all courses",
        description = "Returns all courses"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Courses retrieved successfully"
        )
    })
    @GetMapping
    public ResponseEntity<List<CourseResponseDTO>> getAllCourses() {

        List<CourseResponseDTO> courses =
                courseService.getAllCourses();

        return ResponseEntity.ok(courses);
    }

    @Operation(
        summary = "Get course by ID",
        description = "Returns a course using the course ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Course found successfully"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Course not found"
        )
    })
    @GetMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> getCourseById(
            @PathVariable Long id) {

        CourseResponseDTO course =
                courseService.getCourseById(id);

        return ResponseEntity.ok(course);
    }

    @Operation(
        summary = "Update a course",
        description = "Updates an existing course"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Course updated successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid course data"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Course not found"
        )
    })
    @PutMapping("/{id}")
    public ResponseEntity<CourseResponseDTO> updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody CourseRequestDTO courseDTO) {

        CourseResponseDTO updatedCourse =
                courseService.updateCourse(id, courseDTO);

        return ResponseEntity.ok(updatedCourse);
    }

    @Operation(
        summary = "Delete a course",
        description = "Deletes a course using the course ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "204",
            description = "Course deleted successfully"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Course not found"
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(
            @PathVariable Long id) {

        courseService.deleteCourse(id);

        return ResponseEntity.noContent().build();
    }
}