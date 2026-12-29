package com.sanchez.microservicios_cursos.app.cursos.repositories;

import com.sanchez.microservicios_cursos.app.cursos.models.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

}
