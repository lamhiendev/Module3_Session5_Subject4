package com.github.hienlamdev.subject1.dto.response;

import com.github.hienlamdev.subject1.model.CourseStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CourseResponse {
    private Long id;
    private String title;
    private CourseStatus status;

    private Long instructorId;
    private String instructorName;
}
