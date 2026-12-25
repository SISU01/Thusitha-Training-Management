package com.thusitha.backend.controller;

import com.thusitha.backend.dto.ClassroomRequest;
import com.thusitha.backend.dto.ClassroomResponse;
import com.thusitha.backend.service.ClassroomService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/classrooms")
public class ClassroomController {

    private final ClassroomService classroomService;

    public ClassroomController(ClassroomService classroomService) {
        this.classroomService = classroomService;
    }

    // Create classroom
    @PostMapping
    public ResponseEntity<ClassroomResponse> createClassroom(
            @Valid @RequestBody ClassroomRequest request
    ) {
        ClassroomResponse response =
                classroomService.createClassroom(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get all classrooms with pagination
    @GetMapping
    public ResponseEntity<Page<ClassroomResponse>> getAllClassrooms(
            @PageableDefault(
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.DESC
            )
            Pageable pageable
    ) {
        return ResponseEntity.ok(
                classroomService.getAllClassrooms(pageable)
        );
    }

    // Get classroom by ID
    @GetMapping("/{id}")
    public ResponseEntity<ClassroomResponse> getClassroomById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                classroomService.getClassroomById(id)
        );
    }

    // Update classroom
    @PutMapping("/{id}")
    public ResponseEntity<ClassroomResponse> updateClassroom(
            @PathVariable Long id,
            @Valid @RequestBody ClassroomRequest request
    ) {
        return ResponseEntity.ok(
                classroomService.updateClassroom(id, request)
        );
    }

    // Delete classroom
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClassroom(
            @PathVariable Long id
    ) {
        classroomService.deleteClassroom(id);

        return ResponseEntity.noContent().build();
    }

    // Search classrooms
    @GetMapping("/search")
    public ResponseEntity<Page<ClassroomResponse>> searchClassrooms(
            @RequestParam String keyword,
            @PageableDefault(
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.DESC
            )
            Pageable pageable
    ) {
        return ResponseEntity.ok(
                classroomService.searchClassrooms(keyword, pageable)
        );
    }

    // Filter classrooms by status
    @GetMapping("/status/{status}")
    public ResponseEntity<Page<ClassroomResponse>> getClassroomsByStatus(
            @PathVariable String status,
            @PageableDefault(
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.DESC
            )
            Pageable pageable
    ) {
        return ResponseEntity.ok(
                classroomService.getClassroomsByStatus(status, pageable)
        );
    }
}