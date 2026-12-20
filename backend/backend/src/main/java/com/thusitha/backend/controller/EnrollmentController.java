
package com.thusitha.backend.controller;

import com.thusitha.backend.dto.EnrollmentRequest;
import com.thusitha.backend.dto.EnrollmentResponse;
import com.thusitha.backend.service.EnrollmentService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    // Create Enrollment
    @PostMapping
    public ResponseEntity<EnrollmentResponse> createEnrollment(
            @Valid @RequestBody EnrollmentRequest request) {

        EnrollmentResponse response =
                enrollmentService.createEnrollment(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get All Enrollments
    @GetMapping
    public ResponseEntity<Page<EnrollmentResponse>> getAllEnrollments(
            @PageableDefault(size = 10, sort = "id",
                    direction = Sort.Direction.DESC) Pageable pageable) {

        return ResponseEntity.ok(
                enrollmentService.getAllEnrollments(pageable));
    }

    // Get Enrollment By ID
    @GetMapping("/{id}")
    public ResponseEntity<EnrollmentResponse> getEnrollmentById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                enrollmentService.getEnrollmentById(id));
    }

    // Update Enrollment
    @PutMapping("/{id}")
    public ResponseEntity<EnrollmentResponse> updateEnrollment(
            @PathVariable Long id,
            @Valid @RequestBody EnrollmentRequest request) {

        return ResponseEntity.ok(
                enrollmentService.updateEnrollment(id, request));
    }

    // Delete Enrollment
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEnrollment(
            @PathVariable Long id) {

        enrollmentService.deleteEnrollment(id);

        return ResponseEntity.noContent().build();
    }

    // Get Enrollments By Student
    @GetMapping("/student/{studentId}")
    public ResponseEntity<Page<EnrollmentResponse>> getEnrollmentsByStudent(
            @PathVariable Long studentId,
            @PageableDefault(size = 10, sort = "id",
                    direction = Sort.Direction.DESC) Pageable pageable) {

        return ResponseEntity.ok(
                enrollmentService.getEnrollmentsByStudent(
                        studentId, pageable));
    }

    // Get Enrollments By Course
    @GetMapping("/course/{courseId}")
    public ResponseEntity<Page<EnrollmentResponse>> getEnrollmentsByCourse(
            @PathVariable Long courseId,
            @PageableDefault(size = 10, sort = "id",
                    direction = Sort.Direction.DESC) Pageable pageable) {

        return ResponseEntity.ok(
                enrollmentService.getEnrollmentsByCourse(
                        courseId, pageable));
    }

    // Get Enrollments By Status
    @GetMapping("/status/{status}")
    public ResponseEntity<Page<EnrollmentResponse>> getEnrollmentsByStatus(
            @PathVariable String status,
            @PageableDefault(size = 10, sort = "id",
                    direction = Sort.Direction.DESC) Pageable pageable) {

        return ResponseEntity.ok(
                enrollmentService.getEnrollmentsByStatus(status, pageable));
    }
}
