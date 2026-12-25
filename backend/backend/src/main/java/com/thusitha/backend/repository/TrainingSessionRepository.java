package com.thusitha.backend.repository;

import com.thusitha.backend.entity.TrainingSession;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface TrainingSessionRepository
        extends JpaRepository<TrainingSession, Long> {

    Page<TrainingSession> findByBatchId(Long batchId, Pageable pageable);

    Page<TrainingSession> findByInstructorId(
            Long instructorId,
            Pageable pageable
    );

    Page<TrainingSession> findByClassroomId(
            Long classroomId,
            Pageable pageable
    );

    Page<TrainingSession> findByStatusIgnoreCase(
            String status,
            Pageable pageable
    );

    Page<TrainingSession> findBySessionTitleContainingIgnoreCase(
            String sessionTitle,
            Pageable pageable
    );

    // Check classroom scheduling conflicts
    boolean existsByClassroomIdAndStartDateTimeLessThanAndEndDateTimeGreaterThanAndStatusIgnoreCase(
            Long classroomId,
            LocalDateTime requestedEnd,
            LocalDateTime requestedStart,
            String status
    );

    // Check instructor scheduling conflicts
    boolean existsByInstructorIdAndStartDateTimeLessThanAndEndDateTimeGreaterThanAndStatusIgnoreCase(
            Long instructorId,
            LocalDateTime requestedEnd,
            LocalDateTime requestedStart,
            String status
    );

    // Check batch scheduling conflicts
    boolean existsByBatchIdAndStartDateTimeLessThanAndEndDateTimeGreaterThanAndStatusIgnoreCase(
            Long batchId,
            LocalDateTime requestedEnd,
            LocalDateTime requestedStart,
            String status
    );
    boolean existsByBatchIdAndStartDateTimeLessThanAndEndDateTimeGreaterThanAndStatusIgnoreCaseAndIdNot(
            Long batchId,
            LocalDateTime requestedEnd,
            LocalDateTime requestedStart,
            String status,
            Long id
    );

    boolean existsByInstructorIdAndStartDateTimeLessThanAndEndDateTimeGreaterThanAndStatusIgnoreCaseAndIdNot(
            Long instructorId,
            LocalDateTime requestedEnd,
            LocalDateTime requestedStart,
            String status,
            Long id
    );

    boolean existsByClassroomIdAndStartDateTimeLessThanAndEndDateTimeGreaterThanAndStatusIgnoreCaseAndIdNot(
            Long classroomId,
            LocalDateTime requestedEnd,
            LocalDateTime requestedStart,
            String status,
            Long id
    );
}