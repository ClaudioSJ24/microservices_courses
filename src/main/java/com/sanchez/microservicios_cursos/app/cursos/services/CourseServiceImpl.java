package com.sanchez.microservicios_cursos.app.cursos.services;

import com.sanchez.microservicio_commons.app.commons.models.entity.Exam;
import com.sanchez.microservicio_commons.app.commons.models.entity.Student;
import com.sanchez.microservicios_cursos.app.cursos.exceptions.NotFoundException;
import com.sanchez.microservicios_cursos.app.cursos.models.mappers.MappersCourse;
import com.sanchez.microservicios_cursos.app.cursos.models.dto.CourseRequest;
import com.sanchez.microservicios_cursos.app.cursos.models.dto.CourseResponse;
import com.sanchez.microservicios_cursos.app.cursos.models.entity.Course;
import com.sanchez.microservicios_cursos.app.cursos.repositories.CourseRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CourseResponse> findAll(Pageable pageable) {
        return courseRepository.findAll(pageable)
                .map(MappersCourse::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public CourseResponse findById(Long id) {

        return courseRepository.findById(id)
                .map(MappersCourse::toResponse)
                .orElseThrow(() -> noFoundId(id));
    }



    @Override
    @Transactional
    public List<CourseResponse> createAll(List<CourseRequest> requests) {

        List<Course> entities = requests.stream()
                .map(MappersCourse::toEntity)
                .toList();

        return courseRepository.saveAll(entities).stream()
                .map(MappersCourse::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public CourseResponse update(Long id, CourseRequest request) {

        Course courseUpdate = courseRepository.findById(id)
                .orElseThrow(() -> noFoundId(id));

        courseUpdate.setName(request.name());


        return MappersCourse.toResponse(courseUpdate);
       // return MappersCourse.toResponse(courseRepository.save(courseUpdate));

    }

    @Override
    @Transactional
    public CourseResponse assignStudent(Long id, List<Student> students) {

        Course courseAssignStudent = courseRepository.findById(id)
                .orElseThrow(() -> noFoundId(id));

        students.forEach(courseAssignStudent::addStudent);
        return MappersCourse.toResponse(courseAssignStudent);
    }

    @Override
    @Transactional
    public CourseResponse deleteStudent(Long id, Student student) {
        Course courseDeleteStudent = courseRepository.findById(id)
                .orElseThrow(() -> noFoundId(id));

        courseDeleteStudent.deleteStudent(student);
        return MappersCourse.toResponse(courseDeleteStudent);
    }

    @Override
    @Transactional
    public CourseResponse assignExam(Long id, List<Exam> exams) {

        Course courseAssignExam = courseRepository.findById(id)
                .orElseThrow(() -> noFoundId(id));

        exams.forEach(courseAssignExam::addExam);
        return MappersCourse.toResponse(courseAssignExam);
    }

    @Override
    @Transactional
    public CourseResponse deleteExam(Long id, Exam exam) {

        Course courseDeleteExam = courseRepository.findById(id)
                .orElseThrow(() -> noFoundId(id));

        courseDeleteExam.removeExam(exam);
        return MappersCourse.toResponse(courseDeleteExam);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {

        if (!courseRepository.existsById(id)){
            throw noFoundId(id);
        }
        courseRepository.deleteById(id);

    }

    private NotFoundException noFoundId(Long id) {
        return new NotFoundException("Student with " + id + " no found");
    }
}
