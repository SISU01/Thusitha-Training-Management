package com.thusitha.backend.controller;

import com.thusitha.backend.dto.BatchRequest;
import com.thusitha.backend.dto.BatchResponse;
import com.thusitha.backend.service.BatchService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/batches")
public class BatchController {

    private final BatchService batchService;

    public BatchController(BatchService batchService) {
        this.batchService = batchService;
    }

    // Create a new batch
    @PostMapping
    public ResponseEntity<BatchResponse> createBatch(
            @Valid @RequestBody BatchRequest request
    ) {
        BatchResponse response = batchService.createBatch(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get all batches with pagination
    @GetMapping
    public ResponseEntity<Page<BatchResponse>> getAllBatches(
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return ResponseEntity.ok(batchService.getAllBatches(pageable));
    }

    // Get batch by ID
    @GetMapping("/{id}")
    public ResponseEntity<BatchResponse> getBatchById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(batchService.getBatchById(id));
    }

    // Update batch
    @PutMapping("/{id}")
    public ResponseEntity<BatchResponse> updateBatch(
            @PathVariable Long id,
            @Valid @RequestBody BatchRequest request
    ) {
        return ResponseEntity.ok(batchService.updateBatch(id, request));
    }

    // Delete batch
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBatch(
            @PathVariable Long id
    ) {
        batchService.deleteBatch(id);

        return ResponseEntity.noContent().build();
    }

    // Search batches by name
    @GetMapping("/search")
    public ResponseEntity<Page<BatchResponse>> searchBatches(
            @RequestParam String keyword,
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return ResponseEntity.ok(batchService.searchBatches(keyword, pageable));
    }

    // Get batches by course ID
    @GetMapping("/course/{courseId}")
    public ResponseEntity<Page<BatchResponse>> getBatchesByCourse(
            @PathVariable Long courseId,
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC)
            Pageable pageable
    ) {
        return ResponseEntity.ok(
                batchService.getBatchesByCourse(courseId, pageable)
        );
    }
}