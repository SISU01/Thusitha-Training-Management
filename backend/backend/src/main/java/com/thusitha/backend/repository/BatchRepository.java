package com.thusitha.backend.repository;

import com.thusitha.backend.entity.Batch;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BatchRepository extends JpaRepository<Batch, Long> {

    boolean existsByBatchNameIgnoreCase(String batchName);

    Page<Batch> findByBatchNameContainingIgnoreCase(
            String batchName,
            Pageable pageable
    );

    Page<Batch> findByCourseId(Long courseId, Pageable pageable);
}