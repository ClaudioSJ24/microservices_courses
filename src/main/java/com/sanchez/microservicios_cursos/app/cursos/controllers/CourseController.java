package com.sanchez.microservicios_cursos.app.cursos.controllers;

import com.sanchez.microservicio_commons.app.commons.models.entity.Exam;
import com.sanchez.microservicio_commons.app.commons.models.entity.Student;
import com.sanchez.microservicios_cursos.app.cursos.models.dto.CourseRequest;
import com.sanchez.microservicios_cursos.app.cursos.models.dto.CourseResponse;
import com.sanchez.microservicios_cursos.app.cursos.services.CourseService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController

public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<?> getAllCourses(@PageableDefault(size = 3, sort = "id")Pageable pageable){

        return ResponseEntity.ok().body(courseService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public CourseResponse getByIdCourse(@PathVariable Long id){

        return courseService.findById(id);

    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public List<CourseResponse> createCourses(
            @RequestBody
            @NotEmpty
            @Size(max = 100, message = "The list must contain between 1 and 100 courses")
            List<@Valid CourseRequest> requestList
    ){

        return courseService.createAll(requestList);
    }

    @PutMapping("/{id}")
    public CourseResponse updateCourse(@PathVariable Long id, @Valid @RequestBody CourseRequest request){

        return courseService.update(id, request);
    }
    @PutMapping("/{id}/assign-students")
    public CourseResponse assignStudents(@PathVariable Long id, @Valid @RequestBody List<Student> requests){

        return courseService.assignStudent(id, requests);
    }

    @PutMapping("/{id}/delete-student")
    public CourseResponse deleteStudent(@PathVariable Long id, @Valid @RequestBody Student request){

        return courseService.deleteStudent(id, request);
    }

    @PutMapping("/{id}/assign-exams")
    public CourseResponse assignExams(@PathVariable Long id, @Valid @RequestBody List<Exam> requests){

        return courseService.assignExam(id, requests);
    }

    @PutMapping("/{id}/delete-exam")
    public CourseResponse deleteExam(@PathVariable Long id, @Valid @RequestBody Exam request){

        return courseService.deleteExam(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        courseService.deleteById(id);
    }

}
