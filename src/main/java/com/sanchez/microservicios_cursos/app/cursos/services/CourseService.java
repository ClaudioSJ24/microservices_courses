package com.sanchez.microservicios_cursos.app.cursos.services;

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

    void deleteById(Long Id);


}
