package com.thusitha.backend.controller;

import com.thusitha.backend.dto.InstructorRequest;
import com.thusitha.backend.dto.InstructorResponse;
import com.thusitha.backend.service.InstructorService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    private final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    // Create instructor
    @PostMapping
    public ResponseEntity<InstructorResponse> createInstructor(
            @Valid @RequestBody InstructorRequest request
    ) {
        InstructorResponse response = instructorService.createInstructor(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get all instructors with pagination
    @GetMapping
    public ResponseEntity<Page<InstructorResponse>> getAllInstructors(
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return ResponseEntity.ok(instructorService.getAllInstructors(pageable));
    }

    // Get instructor by ID
    @GetMapping("/{id}")
    public ResponseEntity<InstructorResponse> getInstructorById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(instructorService.getInstructorById(id));
    }

    // Update instructor
    @PutMapping("/{id}")
    public ResponseEntity<InstructorResponse> updateInstructor(
            @PathVariable Long id,
            @Valid @RequestBody InstructorRequest request
    ) {
        return ResponseEntity.ok(instructorService.updateInstructor(id, request));
    }

    // Delete instructor
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructor(
            @PathVariable Long id
    ) {
        instructorService.deleteInstructor(id);

        return ResponseEntity.noContent().build();
    }

    // Search instructors
    @GetMapping("/search")
    public ResponseEntity<Page<InstructorResponse>> searchInstructors(
            @RequestParam String keyword,
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return ResponseEntity.ok(instructorService.searchInstructors(keyword, pageable));
    }
}
