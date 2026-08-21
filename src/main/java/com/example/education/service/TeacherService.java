package com.example.education.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.education.dto.TeacherRequestDTO;
import com.example.education.dto.TeacherResponseDTO;
import com.example.education.entity.Teacher;
import com.example.education.exception.TeacherNotFoundException;
import com.example.education.repository.TeacherRepository;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    // Create teacher
    public TeacherResponseDTO createTeacher(
            TeacherRequestDTO teacherDTO) {

        Teacher teacher = new Teacher();

        teacher.setName(teacherDTO.getName());
        teacher.setEmail(teacherDTO.getEmail());
        teacher.setSubject(teacherDTO.getSubject());

        Teacher savedTeacher =
                teacherRepository.save(teacher);

        return convertToResponseDTO(savedTeacher);
    }

    // Get all teachers
    public List<TeacherResponseDTO> getAllTeachers() {

        return teacherRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    // Get teacher by ID
    public TeacherResponseDTO getTeacherById(Long id) {

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() ->
                        new TeacherNotFoundException(
                                "Teacher not found with id: " + id));

        return convertToResponseDTO(teacher);
    }

    // Update teacher
    public TeacherResponseDTO updateTeacher(
            Long id,
            TeacherRequestDTO teacherDTO) {

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() ->
                        new TeacherNotFoundException(
                                "Teacher not found with id: " + id));

        teacher.setName(teacherDTO.getName());
        teacher.setEmail(teacherDTO.getEmail());
        teacher.setSubject(teacherDTO.getSubject());

        Teacher updatedTeacher =
                teacherRepository.save(teacher);

        return convertToResponseDTO(updatedTeacher);
    }

    // Delete teacher
    public void deleteTeacher(Long id) {

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() ->
                        new TeacherNotFoundException(
                                "Teacher not found with id: " + id));

        teacherRepository.delete(teacher);
    }

    // Convert Entity to Response DTO
    private TeacherResponseDTO convertToResponseDTO(
            Teacher teacher) {

        return new TeacherResponseDTO(
                teacher.getId(),
                teacher.getName(),
                teacher.getEmail(),
                teacher.getSubject()
        );
    }
}