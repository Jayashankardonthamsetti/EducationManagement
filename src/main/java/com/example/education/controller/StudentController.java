package com.example.education.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.education.dto.StudentRequestDTO;
import com.example.education.entity.Student;
import com.example.education.service.StudentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/students")
@Tag(
    name = "Student Controller",
    description = "APIs for managing students"
)
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @Operation(
        summary = "Create a student",
        description = "Creates a new student"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Student created successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid student data"
        )
    })
    @PostMapping
    public ResponseEntity<Student> createStudent(
            @Valid @RequestBody StudentRequestDTO studentDTO) {

        Student savedStudent = studentService.createStudent(studentDTO);

        return ResponseEntity.status(201).body(savedStudent);
    }

    @Operation(
        summary = "Get all students",
        description = "Returns all students"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Students retrieved successfully"
        )
    })
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {

        List<Student> students = studentService.getAllStudents();

        return ResponseEntity.ok(students);
    }

    @Operation(
        summary = "Get student by ID",
        description = "Returns a student using the student ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Student found successfully"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Student not found"
        )
    })
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(
            @PathVariable Long id) {

        Student student = studentService.getStudentById(id);

        return ResponseEntity.ok(student);
    }

    @Operation(
        summary = "Update a student",
        description = "Updates an existing student using the student ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Student updated successfully"
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid student data"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Student not found"
        )
    })
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequestDTO studentDTO) {

        Student updatedStudent =
                studentService.updateStudent(id, studentDTO);

        return ResponseEntity.ok(updatedStudent);
    }

    @Operation(
        summary = "Delete a student",
        description = "Deletes a student using the student ID"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "204",
            description = "Student deleted successfully"
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Student not found"
        )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(
            @PathVariable Long id) {

        studentService.deleteStudent(id);

        return ResponseEntity.noContent().build();
    }

    @Operation(
        summary = "Search students by name",
        description = "Finds students whose names contain the given text"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Search completed successfully"
        )
    })
    @GetMapping("/search")
    public ResponseEntity<List<Student>> searchStudents(
            @RequestParam String name) {

        List<Student> students =
                studentService.searchStudents(name);

        return ResponseEntity.ok(students);
    }

    @Operation(
        summary = "Get students with pagination",
        description = "Returns students using pagination and sorting"
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Students retrieved successfully"
        )
    })
    @GetMapping("/page")
    public ResponseEntity<Page<Student>> getStudents(
            @PageableDefault(size = 5) Pageable pageable) {

        Page<Student> students =
                studentService.getStudents(pageable);

        return ResponseEntity.ok(students);
    }
}