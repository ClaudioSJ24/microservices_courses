package com.sanchez.microservicios_cursos.app.cursos.services;

import com.sanchez.microservicio_commons.app.commons.models.entity.Exam;
import com.sanchez.microservicio_commons.app.commons.models.entity.Student;
import com.sanchez.microservicios_cursos.app.cursos.models.dto.CourseRequest;
import com.sanchez.microservicios_cursos.app.cursos.models.dto.CourseResponse;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CourseService {

    Page<CourseResponse> findAll(Pageable pageable);

    CourseResponse findById(Long id);

    List<CourseResponse> createAll(List<CourseRequest> requests);

    CourseResponse update(Long id, CourseRequest request);

    CourseResponse assignStudent(Long id, List<Student> students);
    CourseResponse deleteStudent(Long id, Student student);

    CourseResponse assignExam(Long id, List<Exam> exams);
    CourseResponse deleteExam(Long id, Exam exam);

    void deleteById(Long Id);


}
