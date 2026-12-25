package com.thusitha.backend.service;

import com.thusitha.backend.dto.TrainingSessionRequest;
import com.thusitha.backend.dto.TrainingSessionResponse;
import com.thusitha.backend.entity.Batch;
import com.thusitha.backend.entity.Classroom;
import com.thusitha.backend.entity.Instructor;
import com.thusitha.backend.entity.TrainingSession;
import com.thusitha.backend.exception.BatchNotFoundException;
import com.thusitha.backend.exception.ClassroomNotFoundException;
import com.thusitha.backend.exception.InstructorNotFoundException;
import com.thusitha.backend.exception.TrainingSessionNotFoundException;
import com.thusitha.backend.repository.BatchRepository;
import com.thusitha.backend.repository.ClassroomRepository;
import com.thusitha.backend.repository.InstructorRepository;
import com.thusitha.backend.repository.TrainingSessionRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class TrainingSessionService {

    private final TrainingSessionRepository trainingSessionRepository;
    private final BatchRepository batchRepository;
    private final InstructorRepository instructorRepository;
    private final ClassroomRepository classroomRepository;

    public TrainingSessionService(
            TrainingSessionRepository trainingSessionRepository,
            BatchRepository batchRepository,
            InstructorRepository instructorRepository,
            ClassroomRepository classroomRepository
    ) {
        this.trainingSessionRepository = trainingSessionRepository;
        this.batchRepository = batchRepository;
        this.instructorRepository = instructorRepository;
        this.classroomRepository = classroomRepository;
    }

    @Transactional
    public TrainingSessionResponse createTrainingSession(
            TrainingSessionRequest request
    ) {
        validateDateTime(request.getStartDateTime(), request.getEndDateTime());

        Batch batch = batchRepository.findById(request.getBatchId())
                .orElseThrow(() -> new BatchNotFoundException(request.getBatchId()));

        Instructor instructor = instructorRepository.findById(request.getInstructorId())
                .orElseThrow(() -> new InstructorNotFoundException(request.getInstructorId()));

        Classroom classroom = classroomRepository.findById(request.getClassroomId())
                .orElseThrow(() -> new ClassroomNotFoundException(request.getClassroomId()));

        String status = request.getStatus() == null
                ? "SCHEDULED"
                : request.getStatus();

        if ("SCHEDULED".equalsIgnoreCase(status)) {
            validateSchedulingConflicts(
                    null,
                    batch.getId(),
                    instructor.getId(),
                    classroom.getId(),
                    request.getStartDateTime(),
                    request.getEndDateTime()
            );
        }

        TrainingSession session = new TrainingSession();
        session.setSessionTitle(request.getSessionTitle());
        session.setBatch(batch);
        session.setInstructor(instructor);
        session.setClassroom(classroom);
        session.setStartDateTime(request.getStartDateTime());
        session.setEndDateTime(request.getEndDateTime());
        session.setDescription(request.getDescription());
        session.setStatus(status);

        return mapToResponse(trainingSessionRepository.save(session));
    }

    @Transactional(readOnly = true)
    public Page<TrainingSessionResponse> getAllTrainingSessions(
            Pageable pageable
    ) {
        return trainingSessionRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public TrainingSessionResponse getTrainingSessionById(Long id) {
        TrainingSession session = findSessionById(id);
        return mapToResponse(session);
    }

    @Transactional
    public TrainingSessionResponse updateTrainingSession(
            Long id,
            TrainingSessionRequest request
    ) {
        TrainingSession session = findSessionById(id);

        validateDateTime(request.getStartDateTime(), request.getEndDateTime());

        Batch batch = batchRepository.findById(request.getBatchId())
                .orElseThrow(() -> new BatchNotFoundException(request.getBatchId()));

        Instructor instructor = instructorRepository.findById(request.getInstructorId())
                .orElseThrow(() -> new InstructorNotFoundException(request.getInstructorId()));

        Classroom classroom = classroomRepository.findById(request.getClassroomId())
                .orElseThrow(() -> new ClassroomNotFoundException(request.getClassroomId()));

        String status = request.getStatus() == null
                ? "SCHEDULED"
                : request.getStatus();

        if ("SCHEDULED".equalsIgnoreCase(status)) {
            validateSchedulingConflicts(
                    id,
                    batch.getId(),
                    instructor.getId(),
                    classroom.getId(),
                    request.getStartDateTime(),
                    request.getEndDateTime()
            );
        }

        session.setSessionTitle(request.getSessionTitle());
        session.setBatch(batch);
        session.setInstructor(instructor);
        session.setClassroom(classroom);
        session.setStartDateTime(request.getStartDateTime());
        session.setEndDateTime(request.getEndDateTime());
        session.setDescription(request.getDescription());
        session.setStatus(status);

        return mapToResponse(trainingSessionRepository.save(session));
    }

    @Transactional
    public void deleteTrainingSession(Long id) {
        TrainingSession session = findSessionById(id);
        trainingSessionRepository.delete(session);
    }

    @Transactional(readOnly = true)
    public Page<TrainingSessionResponse> getSessionsByBatch(
            Long batchId,
            Pageable pageable
    ) {
        if (!batchRepository.existsById(batchId)) {
            throw new BatchNotFoundException(batchId);
        }

        return trainingSessionRepository.findByBatchId(batchId, pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public Page<TrainingSessionResponse> getSessionsByInstructor(
            Long instructorId,
            Pageable pageable
    ) {
        if (!instructorRepository.existsById(instructorId)) {
            throw new InstructorNotFoundException(instructorId);
        }

        return trainingSessionRepository.findByInstructorId(instructorId, pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public Page<TrainingSessionResponse> getSessionsByClassroom(
            Long classroomId,
            Pageable pageable
    ) {
        if (!classroomRepository.existsById(classroomId)) {
            throw new ClassroomNotFoundException(classroomId);
        }

        return trainingSessionRepository.findByClassroomId(classroomId, pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public Page<TrainingSessionResponse> getSessionsByStatus(
            String status,
            Pageable pageable
    ) {
        return trainingSessionRepository.findByStatusIgnoreCase(status, pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public Page<TrainingSessionResponse> searchTrainingSessions(
            String keyword,
            Pageable pageable
    ) {
        return trainingSessionRepository
                .findBySessionTitleContainingIgnoreCase(keyword, pageable)
                .map(this::mapToResponse);
    }

    private TrainingSession findSessionById(Long id) {
        return trainingSessionRepository.findById(id)
                .orElseThrow(() -> new TrainingSessionNotFoundException(id));
    }

    private void validateDateTime(
            LocalDateTime startDateTime,
            LocalDateTime endDateTime
    ) {
        if (endDateTime == null || startDateTime == null
                || !endDateTime.isAfter(startDateTime)) {
            throw new IllegalArgumentException(
                    "End date and time must be after start date and time"
            );
        }
    }

    private void validateSchedulingConflicts(
            Long currentSessionId,
            Long batchId,
            Long instructorId,
            Long classroomId,
            LocalDateTime startDateTime,
            LocalDateTime endDateTime
    ) {
        boolean batchConflict = currentSessionId == null
                ? trainingSessionRepository
                .existsByBatchIdAndStartDateTimeLessThanAndEndDateTimeGreaterThanAndStatusIgnoreCase(
                        batchId, endDateTime, startDateTime, "SCHEDULED")
                : trainingSessionRepository
                .existsByBatchIdAndStartDateTimeLessThanAndEndDateTimeGreaterThanAndStatusIgnoreCaseAndIdNot(
                        batchId, endDateTime, startDateTime, "SCHEDULED", currentSessionId);

        boolean instructorConflict = currentSessionId == null
                ? trainingSessionRepository
                .existsByInstructorIdAndStartDateTimeLessThanAndEndDateTimeGreaterThanAndStatusIgnoreCase(
                        instructorId, endDateTime, startDateTime, "SCHEDULED")
                : trainingSessionRepository
                .existsByInstructorIdAndStartDateTimeLessThanAndEndDateTimeGreaterThanAndStatusIgnoreCaseAndIdNot(
                        instructorId, endDateTime, startDateTime, "SCHEDULED", currentSessionId);

        boolean classroomConflict = currentSessionId == null
                ? trainingSessionRepository
                .existsByClassroomIdAndStartDateTimeLessThanAndEndDateTimeGreaterThanAndStatusIgnoreCase(
                        classroomId, endDateTime, startDateTime, "SCHEDULED")
                : trainingSessionRepository
                .existsByClassroomIdAndStartDateTimeLessThanAndEndDateTimeGreaterThanAndStatusIgnoreCaseAndIdNot(
                        classroomId, endDateTime, startDateTime, "SCHEDULED", currentSessionId);

        if (batchConflict) {
            throw new IllegalArgumentException(
                    "This batch already has a session scheduled during this time"
            );
        }

        if (instructorConflict) {
            throw new IllegalArgumentException(
                    "This instructor already has a session scheduled during this time"
            );
        }

        if (classroomConflict) {
            throw new IllegalArgumentException(
                    "This classroom is already booked during this time"
            );
        }
    }

    private TrainingSessionResponse mapToResponse(TrainingSession session) {
        Instructor instructor = session.getInstructor();

        String instructorName = instructor.getFirstName()
                + " " + instructor.getLastName();

        return new TrainingSessionResponse(
                session.getId(),
                session.getSessionTitle(),
                session.getBatch().getId(),
                session.getBatch().getBatchName(),
                instructor.getId(),
                instructorName,
                session.getClassroom().getId(),
                session.getClassroom().getClassroomName(),
                session.getStartDateTime(),
                session.getEndDateTime(),
                session.getDescription(),
                session.getStatus()
        );
    }
}