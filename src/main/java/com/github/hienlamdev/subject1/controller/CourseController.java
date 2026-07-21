package com.github.hienlamdev.subject1.controller;


import com.github.hienlamdev.subject1.dto.response.ApiResponse;
import com.github.hienlamdev.subject1.dto.response.CourseCreateRequest;
import com.github.hienlamdev.subject1.dto.response.CourseResponse;
import com.github.hienlamdev.subject1.dto.response.PageResponse;
import com.github.hienlamdev.subject1.model.Course;
import com.github.hienlamdev.subject1.model.CourseStatus;
import com.github.hienlamdev.subject1.service.CourseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<CourseResponse>>> getPagedCourses(
            @RequestParam int page,
            @RequestParam int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "ACTIVE") CourseStatus status,
            @RequestParam Sort.Direction direction) {
        PageResponse<CourseResponse> courses = courseService.getPagedCoursesByStatus(page, size, sortBy, direction, status);
        return ResponseEntity.ok(new ApiResponse<>(true, "Courses retrieved successfully", courses));
    }

//    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses() {
//        List<Course> courses = courseService.getAllCourses();
//        ApiResponse<List<Course>> response = new ApiResponse<>(true, "Courses retrieved successfully", courses);
//        return ResponseEntity.ok(response);
//    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable Long id) {
        Course course = courseService.getCourseById(id);
        if (course == null) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
        ApiResponse<Course> response = new ApiResponse<>(true, "Course retrieved successfully", course);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(@RequestBody CourseCreateRequest request) {
        Course createdCourse = courseService.createCourse(request);
        return new ResponseEntity<>(new ApiResponse<>(true, "Course created successfully", createdCourse), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(@PathVariable Long id, @RequestBody CourseCreateRequest request) {
       try {
            return new ResponseEntity<>(new ApiResponse<>(true, "Course updated successfully", courseService.updateCourse(id, request)), HttpStatus.OK);
       } catch (RuntimeException e) {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
       }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> deleteCourse(@PathVariable Long id) {
        try{
            return ResponseEntity.ok(new ApiResponse<>(true, "Course deleted successfully", courseService.deleteCourseById(id)));
        } catch (RuntimeException e) {
            return ResponseEntity.status(404).body(new ApiResponse<>(false, e.getMessage(), null)); // 404 Not Found
        }
    }
}