package com.thusitha.backend.service;

import com.thusitha.backend.dto.BatchRequest;
import com.thusitha.backend.dto.BatchResponse;
import com.thusitha.backend.entity.Batch;
import com.thusitha.backend.entity.Course;
import com.thusitha.backend.exception.BatchNotFoundException;
import com.thusitha.backend.exception.CourseNotFoundException;
import com.thusitha.backend.exception.DuplicateBatchException;
import com.thusitha.backend.repository.BatchRepository;
import com.thusitha.backend.repository.CourseRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BatchService {

    private final BatchRepository batchRepository;
    private final CourseRepository courseRepository;

    public BatchService(
            BatchRepository batchRepository,
            CourseRepository courseRepository
    ) {
        this.batchRepository = batchRepository;
        this.courseRepository = courseRepository;
    }

    // Create a new batch
    @Transactional
    public BatchResponse createBatch(BatchRequest request) {

        validateDates(request);

        if (batchRepository.existsByBatchNameIgnoreCase(request.getBatchName())) {
            throw new DuplicateBatchException();
        }

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new CourseNotFoundException(request.getCourseId()));

        Batch batch = new Batch();

        batch.setBatchName(request.getBatchName());
        batch.setCourse(course);
        batch.setStartDate(request.getStartDate());
        batch.setEndDate(request.getEndDate());
        batch.setStatus(
                request.getStatus() == null ? "ACTIVE" : request.getStatus()
        );

        Batch savedBatch = batchRepository.save(batch);

        return mapToResponse(savedBatch);
    }

    // Get all batches with pagination
    @Transactional(readOnly = true)
    public Page<BatchResponse> getAllBatches(Pageable pageable) {

        return batchRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    // Get batch by ID
    @Transactional(readOnly = true)
    public BatchResponse getBatchById(Long id) {

        Batch batch = batchRepository.findById(id)
                .orElseThrow(() -> new BatchNotFoundException(id));

        return mapToResponse(batch);
    }

    // Update batch
    @Transactional
    public BatchResponse updateBatch(Long id, BatchRequest request) {

        validateDates(request);

        Batch batch = batchRepository.findById(id)
                .orElseThrow(() -> new BatchNotFoundException(id));

        boolean nameChanged = !batch.getBatchName()
                .equalsIgnoreCase(request.getBatchName());

        if (nameChanged &&
                batchRepository.existsByBatchNameIgnoreCase(request.getBatchName())) {
            throw new DuplicateBatchException();
        }

        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new CourseNotFoundException(request.getCourseId()));

        batch.setBatchName(request.getBatchName());
        batch.setCourse(course);
        batch.setStartDate(request.getStartDate());
        batch.setEndDate(request.getEndDate());
        batch.setStatus(
                request.getStatus() == null ? "ACTIVE" : request.getStatus()
        );

        Batch updatedBatch = batchRepository.save(batch);

        return mapToResponse(updatedBatch);
    }

    // Delete batch
    @Transactional
    public void deleteBatch(Long id) {

        Batch batch = batchRepository.findById(id)
                .orElseThrow(() -> new BatchNotFoundException(id));

        batchRepository.delete(batch);
    }

    // Search batches by name
    @Transactional(readOnly = true)
    public Page<BatchResponse> searchBatches(
            String keyword,
            Pageable pageable
    ) {

        return batchRepository
                .findByBatchNameContainingIgnoreCase(keyword, pageable)
                .map(this::mapToResponse);
    }

    // Get batches by course ID
    @Transactional(readOnly = true)
    public Page<BatchResponse> getBatchesByCourse(
            Long courseId,
            Pageable pageable
    ) {

        if (!courseRepository.existsById(courseId)) {
            throw new CourseNotFoundException(courseId);
        }

        return batchRepository.findByCourseId(courseId, pageable)
                .map(this::mapToResponse);
    }

    // Validate batch dates
    private void validateDates(BatchRequest request) {

        if (request.getStartDate() != null &&
                request.getEndDate() != null &&
                request.getEndDate().isBefore(request.getStartDate())) {

            throw new IllegalArgumentException(
                    "End date cannot be before start date"
            );
        }
    }

    // Convert Entity to Response DTO
    private BatchResponse mapToResponse(Batch batch) {

        return new BatchResponse(
                batch.getId(),
                batch.getBatchName(),
                batch.getCourse().getId(),
                batch.getCourse().getCourseName(),
                batch.getCourse().getCourseCode(),
                batch.getStartDate(),
                batch.getEndDate(),
                batch.getStatus()
        );
    }
}