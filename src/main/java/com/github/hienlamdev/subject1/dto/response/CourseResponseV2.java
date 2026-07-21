package com.github.hienlamdev.subject1.dto.response;

import com.github.hienlamdev.subject1.model.CourseStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CourseResponseV2 {
    private Long id;
    private String title;
    @Enumerated(EnumType.STRING)
    private CourseStatus status;
}
