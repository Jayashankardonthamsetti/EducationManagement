package com.example.education.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.education.dto.EnrollmentRequestDTO;
import com.example.education.dto.EnrollmentResponseDTO;
import com.example.education.entity.Enrollment;
import com.example.education.exception.CourseNotFoundException;
import com.example.education.exception.EnrollmentNotFoundException;
import com.example.education.exception.StudentNotFoundException;
import com.example.education.repository.CourseRepository;
import com.example.education.repository.EnrollmentRepository;
import com.example.education.repository.StudentRepository;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(
            EnrollmentRepository enrollmentRepository,
            StudentRepository studentRepository,
            CourseRepository courseRepository) {

        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    // Create enrollment
    public EnrollmentResponseDTO createEnrollment(
            EnrollmentRequestDTO enrollmentDTO) {

        // Check student exists
        studentRepository.findById(enrollmentDTO.getStudentId())
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id: "
                                        + enrollmentDTO.getStudentId()));

        // Check course exists
        courseRepository.findById(enrollmentDTO.getCourseId())
                .orElseThrow(() ->
                        new CourseNotFoundException(
                                "Course not found with id: "
                                        + enrollmentDTO.getCourseId()));

        Enrollment enrollment = new Enrollment();

        enrollment.setStudentId(enrollmentDTO.getStudentId());
        enrollment.setCourseId(enrollmentDTO.getCourseId());

        Enrollment savedEnrollment =
                enrollmentRepository.save(enrollment);

        return convertToResponseDTO(savedEnrollment);
    }

    // Get all enrollments
    public List<EnrollmentResponseDTO> getAllEnrollments() {

        return enrollmentRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Get enrollment by ID
    public EnrollmentResponseDTO getEnrollmentById(Long id) {

        Enrollment enrollment =
                enrollmentRepository.findById(id)
                        .orElseThrow(() ->
                                new EnrollmentNotFoundException(
                                        "Enrollment not found with id: "
                                                + id));

        return convertToResponseDTO(enrollment);
    }

    // Update enrollment
    public EnrollmentResponseDTO updateEnrollment(
            Long id,
            EnrollmentRequestDTO enrollmentDTO) {

        Enrollment enrollment =
                enrollmentRepository.findById(id)
                        .orElseThrow(() ->
                                new EnrollmentNotFoundException(
                                        "Enrollment not found with id: "
                                                + id));

        // Check student exists
        studentRepository.findById(enrollmentDTO.getStudentId())
                .orElseThrow(() ->
                        new StudentNotFoundException(
                                "Student not found with id: "
                                        + enrollmentDTO.getStudentId()));

        // Check course exists
        courseRepository.findById(enrollmentDTO.getCourseId())
                .orElseThrow(() ->
                        new CourseNotFoundException(
                                "Course not found with id: "
                                        + enrollmentDTO.getCourseId()));

        enrollment.setStudentId(enrollmentDTO.getStudentId());
        enrollment.setCourseId(enrollmentDTO.getCourseId());

        Enrollment updatedEnrollment =
                enrollmentRepository.save(enrollment);

        return convertToResponseDTO(updatedEnrollment);
    }

    // Delete enrollment
    public void deleteEnrollment(Long id) {

        Enrollment enrollment =
                enrollmentRepository.findById(id)
                        .orElseThrow(() ->
                                new EnrollmentNotFoundException(
                                        "Enrollment not found with id: "
                                                + id));

        enrollmentRepository.delete(enrollment);
    }

    // Convert Entity to Response DTO
    private EnrollmentResponseDTO convertToResponseDTO(
            Enrollment enrollment) {

        return new EnrollmentResponseDTO(
                enrollment.getId(),
                enrollment.getStudentId(),
                enrollment.getCourseId(),
                enrollment.getEnrollmentDate()
        );
    }
}