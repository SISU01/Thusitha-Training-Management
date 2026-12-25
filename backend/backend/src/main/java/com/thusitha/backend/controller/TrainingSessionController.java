package com.thusitha.backend.controller;

import com.thusitha.backend.dto.TrainingSessionRequest;
import com.thusitha.backend.dto.TrainingSessionResponse;
import com.thusitha.backend.service.TrainingSessionService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/training-sessions")
public class TrainingSessionController {

    private final TrainingSessionService trainingSessionService;

    public TrainingSessionController(
            TrainingSessionService trainingSessionService
    ) {
        this.trainingSessionService = trainingSessionService;
    }

    @PostMapping
    public ResponseEntity<TrainingSessionResponse> createTrainingSession(
            @Valid @RequestBody TrainingSessionRequest request
    ) {
        TrainingSessionResponse response =
                trainingSessionService.createTrainingSession(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<TrainingSessionResponse>> getAllTrainingSessions(
            @PageableDefault(
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.DESC
            ) Pageable pageable
    ) {
        return ResponseEntity.ok(
                trainingSessionService.getAllTrainingSessions(pageable)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainingSessionResponse> getTrainingSessionById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                trainingSessionService.getTrainingSessionById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrainingSessionResponse> updateTrainingSession(
            @PathVariable Long id,
            @Valid @RequestBody TrainingSessionRequest request
    ) {
        return ResponseEntity.ok(
                trainingSessionService.updateTrainingSession(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrainingSession(
            @PathVariable Long id
    ) {
        trainingSessionService.deleteTrainingSession(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/batch/{batchId}")
    public ResponseEntity<Page<TrainingSessionResponse>> getSessionsByBatch(
            @PathVariable Long batchId,
            @PageableDefault(size = 10, sort = "id",
                    direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ResponseEntity.ok(
                trainingSessionService.getSessionsByBatch(batchId, pageable)
        );
    }

    @GetMapping("/instructor/{instructorId}")
    public ResponseEntity<Page<TrainingSessionResponse>> getSessionsByInstructor(
            @PathVariable Long instructorId,
            @PageableDefault(size = 10, sort = "id",
                    direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ResponseEntity.ok(
                trainingSessionService.getSessionsByInstructor(
                        instructorId, pageable
                )
        );
    }

    @GetMapping("/classroom/{classroomId}")
    public ResponseEntity<Page<TrainingSessionResponse>> getSessionsByClassroom(
            @PathVariable Long classroomId,
            @PageableDefault(size = 10, sort = "id",
                    direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ResponseEntity.ok(
                trainingSessionService.getSessionsByClassroom(
                        classroomId, pageable
                )
        );
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<TrainingSessionResponse>> getSessionsByStatus(
            @PathVariable String status,
            @PageableDefault(size = 10, sort = "id",
                    direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ResponseEntity.ok(
                trainingSessionService.getSessionsByStatus(status, pageable)
        );
    }

    @GetMapping("/search")
    public ResponseEntity<Page<TrainingSessionResponse>> searchTrainingSessions(
            @RequestParam String keyword,
            @PageableDefault(size = 10, sort = "id",
                    direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ResponseEntity.ok(
                trainingSessionService.searchTrainingSessions(
                        keyword, pageable
                )
        );
    }
}