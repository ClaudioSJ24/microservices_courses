package com.sanchez.microservicios_cursos.app.cursos.models.dto;

import com.sanchez.microservicio_commons.app.commons.models.entity.Exam;
import com.sanchez.microservicio_commons.app.commons.models.entity.Student;

import java.time.LocalDateTime;
import java.util.List;

public record CourseResponse(
        Long id,
        String name,
        List<Student> students,
        List<Exam> exams,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
