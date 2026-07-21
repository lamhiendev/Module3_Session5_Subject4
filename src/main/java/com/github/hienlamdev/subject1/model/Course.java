package com.github.hienlamdev.subject1.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "title")
    private String title;
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private CourseStatus status;
    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Instructor instructor;
    @JsonIgnore
    @OneToMany(mappedBy = "course")
    private List<StudentEnrollment> enrollments;
}
