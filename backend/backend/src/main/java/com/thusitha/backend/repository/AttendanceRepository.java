package com.thusitha.backend.repository;

import com.thusitha.backend.entity.Attendance;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AttendanceRepository
        extends JpaRepository<Attendance, Long> {

    boolean existsByStudentIdAndTrainingSessionId(
            Long studentId,
            Long trainingSessionId
    );

    Page<Attendance> findByTrainingSessionId(
            Long trainingSessionId,
            Pageable pageable
    );

    Page<Attendance> findByStudentId(
            Long studentId,
            Pageable pageable
    );

    Page<Attendance> findByStatusIgnoreCase(
            String status,
            Pageable pageable
    );

    List<Attendance> findByStudentId(Long studentId);

    long countByStudentId(Long studentId);

    long countByStudentIdAndStatusIgnoreCase(
            Long studentId,
            String status
    );

    long countByTrainingSessionId(Long trainingSessionId);

    long countByTrainingSessionIdAndStatusIgnoreCase(
            Long trainingSessionId,
            String status
    );
}