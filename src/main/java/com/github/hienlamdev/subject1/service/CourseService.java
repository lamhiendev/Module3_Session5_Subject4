package com.github.hienlamdev.subject1.service;

import com.github.hienlamdev.subject1.dto.response.CourseCreateRequest;
import com.github.hienlamdev.subject1.dto.response.CourseResponse;
import com.github.hienlamdev.subject1.dto.response.CourseResponseV2;
import com.github.hienlamdev.subject1.dto.response.PageResponse;
import com.github.hienlamdev.subject1.model.Course;
import com.github.hienlamdev.subject1.model.CourseStatus;
import com.github.hienlamdev.subject1.model.Instructor;
import com.github.hienlamdev.subject1.repository.CourseRepository;
import com.github.hienlamdev.subject1.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

import static ch.qos.logback.core.joran.JoranConstants.NULL;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;
    @Autowired
    public CourseService(CourseRepository courseRepository, InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }
    @Autowired
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public Course createCourse(CourseCreateRequest req) {
        Course newCourse = new Course();
        newCourse.setTitle(req.getTitle());
        newCourse.setStatus(req.getStatus());
        Instructor instructor = instructorRepository.findById(req.getInstructorId()).orElseThrow(() -> new RuntimeException("Instructor not found"));
        newCourse.setInstructor(instructor);
        return courseRepository.save(newCourse);
    }

    public Course updateCourse(Long id, CourseCreateRequest req) {
        Course existingCourse = courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
        existingCourse.setTitle(req.getTitle());
        existingCourse.setStatus(req.getStatus());
        Instructor instructor = instructorRepository.findById(req.getInstructorId()).orElseThrow(() -> new RuntimeException("Instructor not found"));
        existingCourse.setInstructor(instructor);
        return courseRepository.save(existingCourse);
    }

    public Course deleteCourseById(Long id) {
        Course deleted = courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
        courseRepository.deleteById(id);
        return deleted;
    }

    public PageResponse<CourseResponse> getPagedCourses(int page, int size, String sortBy, Sort.Direction direction) {
        if(page < 0){
            page = 0;
        }
        if(sortBy == NULL){
            sortBy = "id";
        }
        Sort.Direction sortDirection = (direction != null) ? direction : Sort.Direction.ASC;
        Sort sort = Sort.by(sortDirection, sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Course> coursePage = courseRepository.findAll(pageable);

        Page<CourseResponse> courseResponsePage = coursePage.map(this::mapToCourseResponse);

        return mapToPageResponse(courseResponsePage);
    }

    private CourseResponse mapToCourseResponse(Course course) {
        CourseResponse response = CourseResponse.builder()
                .id(course.getId())
                .title(course.getTitle())
                .status(course.getStatus())
                .build();
        if(course.getInstructor() != null){
           response.setInstructorName(course.getInstructor().getName());
           response.setInstructorEmail(course.getInstructor().getEmail());
        }
        return response;
    }

    private <T>PageResponse<T> mapToPageResponse(Page<T> courseResponsePage) {
        PageResponse<T> pageResponse = PageResponse.<T>builder()
                .items(courseResponsePage.getContent())
                .page(courseResponsePage.getNumber())
                .size(courseResponsePage.getSize())
                .totalItems(courseResponsePage.getTotalElements())
                .totalPages(courseResponsePage.getTotalPages())
                .isLast(courseResponsePage.isLast())
                .build();

        return pageResponse;
    }

    public PageResponse<CourseResponse> getPagedCoursesByStatus(int page, int size, String sortBy, Sort.Direction direction, CourseStatus status) {
        if(page < 0){
            page = 0;
        }
        if(sortBy == NULL){
            sortBy = "id";
        }
        Sort.Direction sortDirection = (direction != null) ? direction : Sort.Direction.ASC;
        Sort sort = Sort.by(sortDirection, sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Course> coursePage = courseRepository.findByStatus(status, pageable);

        Page<CourseResponse> courseResponsePage = coursePage.map(this::mapToCourseResponse);

        return mapToPageResponse(courseResponsePage);
    }

    public PageResponse<CourseResponseV2> getPageCoursesV2(int page, int size, String sortBy, Sort.Direction direction, CourseStatus status) {
        if(page < 0){
            page = 0;
        }
        if(sortBy == null){
            sortBy = "id";
        }
        Sort.Direction sortDirection = (direction != null) ? direction : Sort.Direction.ASC;
        Sort sort = Sort.by(sortDirection, sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<CourseResponseV2> courseResponsePage = courseRepository.findAllByStatusV2(status,pageable);

        return mapToPageResponse(courseResponsePage);
    }
}
