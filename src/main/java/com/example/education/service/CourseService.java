package com.example.education.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.education.dto.CourseRequestDTO;
import com.example.education.dto.CourseResponseDTO;
import com.example.education.entity.Course;
import com.example.education.exception.CourseNotFoundException;
import com.example.education.repository.CourseRepository;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public CourseResponseDTO createCourse(CourseRequestDTO courseDTO) {

        Course course = new Course();

        course.setName(courseDTO.getName());
        course.setDescription(courseDTO.getDescription());
        course.setDuration(courseDTO.getDuration());

        Course savedCourse = courseRepository.save(course);

        return convertToResponseDTO(savedCourse);
    }

    public List<CourseResponseDTO> getAllCourses() {

        return courseRepository.findAll()
                .stream()
                .map(this::convertToResponseDTO)
                .toList();
    }

    public CourseResponseDTO getCourseById(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new CourseNotFoundException(
                                "Course not found with id: " + id));

        return convertToResponseDTO(course);
    }

    public CourseResponseDTO updateCourse(
            Long id,
            CourseRequestDTO courseDTO) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new CourseNotFoundException(
                                "Course not found with id: " + id));

        course.setName(courseDTO.getName());
        course.setDescription(courseDTO.getDescription());
        course.setDuration(courseDTO.getDuration());

        Course updatedCourse = courseRepository.save(course);

        return convertToResponseDTO(updatedCourse);
    }

    public void deleteCourse(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new CourseNotFoundException(
                                "Course not found with id: " + id));

        courseRepository.delete(course);
    }

    private CourseResponseDTO convertToResponseDTO(Course course) {

        return new CourseResponseDTO(
                course.getId(),
                course.getName(),
                course.getDescription(),
                course.getDuration()
        );
    }
}