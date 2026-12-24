package com.thusitha.backend.service;

import com.thusitha.backend.dto.ClassroomRequest;
import com.thusitha.backend.dto.ClassroomResponse;
import com.thusitha.backend.entity.Classroom;
import com.thusitha.backend.exception.ClassroomNotFoundException;
import com.thusitha.backend.exception.DuplicateClassroomException;
import com.thusitha.backend.repository.ClassroomRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClassroomService {

    private final ClassroomRepository classroomRepository;

    public ClassroomService(ClassroomRepository classroomRepository) {
        this.classroomRepository = classroomRepository;
    }

    // Create a new classroom
    @Transactional
    public ClassroomResponse createClassroom(ClassroomRequest request) {

        if (classroomRepository.existsByRoomCodeIgnoreCase(request.getRoomCode())) {
            throw new DuplicateClassroomException();
        }

        Classroom classroom = new Classroom();

        classroom.setRoomCode(request.getRoomCode());
        classroom.setClassroomName(request.getClassroomName());
        classroom.setLocation(request.getLocation());
        classroom.setCapacity(request.getCapacity());
        classroom.setStatus(
                request.getStatus() == null ? "ACTIVE" : request.getStatus()
        );

        Classroom savedClassroom = classroomRepository.save(classroom);

        return mapToResponse(savedClassroom);
    }

    // Get all classrooms with pagination
    @Transactional(readOnly = true)
    public Page<ClassroomResponse> getAllClassrooms(Pageable pageable) {

        return classroomRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    // Get classroom by ID
    @Transactional(readOnly = true)
    public ClassroomResponse getClassroomById(Long id) {

        Classroom classroom = classroomRepository.findById(id)
                .orElseThrow(() -> new ClassroomNotFoundException(id));

        return mapToResponse(classroom);
    }

    // Update classroom
    @Transactional
    public ClassroomResponse updateClassroom(
            Long id,
            ClassroomRequest request
    ) {

        Classroom classroom = classroomRepository.findById(id)
                .orElseThrow(() -> new ClassroomNotFoundException(id));

        boolean roomCodeChanged = !classroom.getRoomCode()
                .equalsIgnoreCase(request.getRoomCode());

        if (roomCodeChanged &&
                classroomRepository.existsByRoomCodeIgnoreCase(request.getRoomCode())) {
            throw new DuplicateClassroomException();
        }

        classroom.setRoomCode(request.getRoomCode());
        classroom.setClassroomName(request.getClassroomName());
        classroom.setLocation(request.getLocation());
        classroom.setCapacity(request.getCapacity());
        classroom.setStatus(
                request.getStatus() == null ? "ACTIVE" : request.getStatus()
        );

        Classroom updatedClassroom = classroomRepository.save(classroom);

        return mapToResponse(updatedClassroom);
    }

    // Delete classroom
    @Transactional
    public void deleteClassroom(Long id) {

        Classroom classroom = classroomRepository.findById(id)
                .orElseThrow(() -> new ClassroomNotFoundException(id));

        classroomRepository.delete(classroom);
    }

    // Search classrooms by name or room code
    @Transactional(readOnly = true)
    public Page<ClassroomResponse> searchClassrooms(
            String keyword,
            Pageable pageable
    ) {

        return classroomRepository
                .findByClassroomNameContainingIgnoreCaseOrRoomCodeContainingIgnoreCase(
                        keyword,
                        keyword,
                        pageable
                )
                .map(this::mapToResponse);
    }

    // Filter classrooms by status
    @Transactional(readOnly = true)
    public Page<ClassroomResponse> getClassroomsByStatus(
            String status,
            Pageable pageable
    ) {

        return classroomRepository.findByStatusIgnoreCase(status, pageable)
                .map(this::mapToResponse);
    }

    // Convert Entity to Response DTO
    private ClassroomResponse mapToResponse(Classroom classroom) {

        return new ClassroomResponse(
                classroom.getId(),
                classroom.getRoomCode(),
                classroom.getClassroomName(),
                classroom.getLocation(),
                classroom.getCapacity(),
                classroom.getStatus()
        );
    }
}