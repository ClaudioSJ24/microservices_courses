package com.sanchez.microservicios_cursos.app.cursos.models.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CourseRequest(
        @NotBlank @Size(max = 100) String name
) {
}
