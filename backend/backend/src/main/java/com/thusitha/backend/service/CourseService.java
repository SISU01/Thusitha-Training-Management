
package com.thusitha.backend.service;

import com.thusitha.backend.dto.CourseRequest;
import com.thusitha.backend.dto.CourseResponse;
import com.thusitha.backend.entity.Course;
import com.thusitha.backend.repository.CourseRepository;
import com.thusitha.backend.exception.DuplicateCourseCodeException;
import com.thusitha.backend.exception.CourseNotFoundException;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    // Create Course
    public CourseResponse createCourse(CourseRequest request) {

        if (courseRepository.existsByCourseCode(request.getCourseCode())) {
            throw new DuplicateCourseCodeException(request.getCourseCode());
        }

        Course course = new Course(
                request.getCourseName(),
                request.getCourseCode(),
                request.getDescription(),
                request.getDuration(),
                request.getFee(),
                request.getStatus()
        );

        Course savedCourse = courseRepository.save(course);

        return convertToResponse(savedCourse);
    }

    // Get All Courses with Pagination
    public Page<CourseResponse> getAllCourses(Pageable pageable) {

        return courseRepository.findAll(pageable)
                .map(this::convertToResponse);
    }

    // Get Course By ID
    public CourseResponse getCourseById(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(id));

        return convertToResponse(course);
    }

    // Update Course
    public CourseResponse updateCourse(Long id, CourseRequest request) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(id));

        // Check duplicate course code
        if (!course.getCourseCode().equals(request.getCourseCode())
                && courseRepository.existsByCourseCode(request.getCourseCode())) {

            throw new DuplicateCourseCodeException(request.getCourseCode());
        }

        course.setCourseName(request.getCourseName());
        course.setCourseCode(request.getCourseCode());
        course.setDescription(request.getDescription());
        course.setDuration(request.getDuration());
        course.setFee(request.getFee());
        course.setStatus(request.getStatus());

        Course updatedCourse = courseRepository.save(course);

        return convertToResponse(updatedCourse);
    }

    // Delete Course
    public void deleteCourse(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException(id));

        courseRepository.delete(course);
    }

    // Search Courses
    public Page<CourseResponse> searchCourses(
            String keyword, Pageable pageable) {

        return courseRepository
                .findByCourseNameContainingIgnoreCaseOrCourseCodeContainingIgnoreCase(
                        keyword, keyword, pageable)
                .map(this::convertToResponse);
    }

    // Convert Entity to Response DTO
    private CourseResponse convertToResponse(Course course) {

        return new CourseResponse(
                course.getId(),
                course.getCourseName(),
                course.getCourseCode(),
                course.getDescription(),
                course.getDuration(),
                course.getFee(),
                course.getStatus()
        );
    }
}
