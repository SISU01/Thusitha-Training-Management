package com.thusitha.backend.repository;

import com.thusitha.backend.entity.Classroom;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassroomRepository extends JpaRepository<Classroom, Long> {

    boolean existsByRoomCodeIgnoreCase(String roomCode);

    Page<Classroom> findByClassroomNameContainingIgnoreCaseOrRoomCodeContainingIgnoreCase(
            String classroomName,
            String roomCode,
            Pageable pageable
    );

    Page<Classroom> findByStatusIgnoreCase(
            String status,
            Pageable pageable
    );
}