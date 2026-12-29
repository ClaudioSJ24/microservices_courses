package com.sanchez.microservicios_cursos.app.cursos.models.mappers;

import com.sanchez.microservicios_cursos.app.cursos.models.dto.CourseRequest;
import com.sanchez.microservicios_cursos.app.cursos.models.dto.CourseResponse;
import com.sanchez.microservicios_cursos.app.cursos.models.entity.Course;

public final class MappersCourse {

    public static CourseResponse toResponse(Course course){

        return new CourseResponse(
                course.getId(),
                course.getName(),
                course.getStudents(),
                course.getExams(),
                course.getCreatedAt(),
                course.getUpdatedAt()
        );
    }

    public static Course toEntity(CourseRequest courseRequest){

        return new Course(
                courseRequest.name()
        );
    }
}
