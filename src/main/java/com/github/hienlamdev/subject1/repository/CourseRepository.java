package com.github.hienlamdev.subject1.repository;

import com.github.hienlamdev.subject1.dto.response.CourseResponseV2;
import com.github.hienlamdev.subject1.model.Course;
import com.github.hienlamdev.subject1.model.CourseStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    @Query("Select c from Course c where c.status = :status")
    Page<Course> findByStatus(@Param("status") CourseStatus status, Pageable pageable);

    @Query("""
            SELECT new com.github.hienlamdev.subject1.dto.response.CourseResponseV2(
                    c.id,
                    c.title,
                    c.status
                    )
            FROM Course c
            WHERE c.status = :status
            """)
    Page<CourseResponseV2> findAllByStatusV2(@Param("status") CourseStatus status, Pageable pageable);
}
