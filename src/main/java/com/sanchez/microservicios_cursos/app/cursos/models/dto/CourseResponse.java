package com.sanchez.microservicios_cursos.app.cursos.models.dto;

import java.time.LocalDateTime;

public record CourseResponse(
        Long id,
        String name,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
