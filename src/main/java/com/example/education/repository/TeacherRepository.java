package com.example.education.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.education.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
}