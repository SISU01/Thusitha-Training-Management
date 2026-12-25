package com.thusitha.backend.service;

import com.thusitha.backend.dto.AttendanceRequest;
import com.thusitha.backend.dto.AttendanceResponse;
import com.thusitha.backend.dto.AttendanceSummaryResponse;
import com.thusitha.backend.entity.Attendance;
import com.thusitha.backend.entity.Student;
import com.thusitha.backend.entity.TrainingSession;
import com.thusitha.backend.exception.AttendanceNotFoundException;
import com.thusitha.backend.exception.DuplicateAttendanceException;
import com.thusitha.backend.exception.StudentNotFoundException;
import com.thusitha.backend.exception.TrainingSessionNotFoundException;
import com.thusitha.backend.repository.AttendanceRepository;
import com.thusitha.backend.repository.StudentRepository;
import com.thusitha.backend.repository.TrainingSessionRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final StudentRepository studentRepository;
    private final TrainingSessionRepository trainingSessionRepository;

    public AttendanceService(
            AttendanceRepository attendanceRepository,
            StudentRepository studentRepository,
            TrainingSessionRepository trainingSessionRepository
    ) {
        this.attendanceRepository = attendanceRepository;
        this.studentRepository = studentRepository;
        this.trainingSessionRepository = trainingSessionRepository;
    }

    @Transactional
    public AttendanceResponse createAttendance(AttendanceRequest request) {

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() ->
                        new StudentNotFoundException(request.getStudentId()));

        TrainingSession session =
                trainingSessionRepository.findById(request.getTrainingSessionId())
                        .orElseThrow(() ->
                                new TrainingSessionNotFoundException(
                                        request.getTrainingSessionId()));

        if (attendanceRepository.existsByStudentIdAndTrainingSessionId(
                student.getId(), session.getId())) {
            throw new DuplicateAttendanceException();
        }

        Attendance attendance = new Attendance();
        attendance.setStudent(student);
        attendance.setTrainingSession(session);
        attendance.setStatus(normalizeStatus(request.getStatus()));
        attendance.setRemarks(request.getRemarks());

        return mapToResponse(attendanceRepository.save(attendance));
    }

    @Transactional(readOnly = true)
    public Page<AttendanceResponse> getAllAttendance(Pageable pageable) {
        return attendanceRepository.findAll(pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public AttendanceResponse getAttendanceById(Long id) {
        return mapToResponse(findAttendanceById(id));
    }

    @Transactional
    public AttendanceResponse updateAttendance(
            Long id,
            AttendanceRequest request
    ) {
        Attendance attendance = findAttendanceById(id);

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() ->
                        new StudentNotFoundException(request.getStudentId()));

        TrainingSession session =
                trainingSessionRepository.findById(request.getTrainingSessionId())
                        .orElseThrow(() ->
                                new TrainingSessionNotFoundException(
                                        request.getTrainingSessionId()));

        boolean relationshipChanged =
                !attendance.getStudent().getId().equals(student.getId())
                        || !attendance.getTrainingSession().getId().equals(session.getId());

        if (relationshipChanged &&
                attendanceRepository.existsByStudentIdAndTrainingSessionId(
                        student.getId(), session.getId())) {
            throw new DuplicateAttendanceException();
        }

        attendance.setStudent(student);
        attendance.setTrainingSession(session);
        attendance.setStatus(normalizeStatus(request.getStatus()));
        attendance.setRemarks(request.getRemarks());

        return mapToResponse(attendanceRepository.save(attendance));
    }

    @Transactional
    public void deleteAttendance(Long id) {
        Attendance attendance = findAttendanceById(id);
        attendanceRepository.delete(attendance);
    }

    @Transactional(readOnly = true)
    public Page<AttendanceResponse> getAttendanceBySession(
            Long sessionId,
            Pageable pageable
    ) {
        if (!trainingSessionRepository.existsById(sessionId)) {
            throw new TrainingSessionNotFoundException(sessionId);
        }

        return attendanceRepository.findByTrainingSessionId(sessionId, pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public Page<AttendanceResponse> getAttendanceByStudent(
            Long studentId,
            Pageable pageable
    ) {
        if (!studentRepository.existsById(studentId)) {
            throw new StudentNotFoundException(studentId);
        }

        return attendanceRepository.findByStudentId(studentId, pageable)
                .map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public Page<AttendanceResponse> getAttendanceByStatus(
            String status,
            Pageable pageable
    ) {
        String normalizedStatus = normalizeStatus(status);

        return attendanceRepository.findByStatusIgnoreCase(
                normalizedStatus, pageable
        ).map(this::mapToResponse);
    }

    @Transactional(readOnly = true)
    public AttendanceSummaryResponse getStudentAttendanceSummary(
            Long studentId
    ) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));

        long total = attendanceRepository.countByStudentId(studentId);

        long present = attendanceRepository
                .countByStudentIdAndStatusIgnoreCase(studentId, "PRESENT");

        long absent = attendanceRepository
                .countByStudentIdAndStatusIgnoreCase(studentId, "ABSENT");

        long late = attendanceRepository
                .countByStudentIdAndStatusIgnoreCase(studentId, "LATE");

        // LATE is counted as attended.
        double percentage = total == 0
                ? 0.0
                : ((present + late) * 100.0) / total;

        String studentName = student.getFirstName()
                + " " + student.getLastName();

        return new AttendanceSummaryResponse(
                studentId,
                studentName,
                total,
                present,
                absent,
                late,
                Math.round(percentage * 100.0) / 100.0
        );
    }

    private Attendance findAttendanceById(Long id) {
        return attendanceRepository.findById(id)
                .orElseThrow(() -> new AttendanceNotFoundException(id));
    }

    private String normalizeStatus(String status) {
        if (status == null) {
            throw new IllegalArgumentException(
                    "Attendance status is required"
            );
        }

        String normalized = status.trim().toUpperCase(Locale.ROOT);

        if (!normalized.equals("PRESENT")
                && !normalized.equals("ABSENT")
                && !normalized.equals("LATE")) {
            throw new IllegalArgumentException(
                    "Status must be PRESENT, ABSENT or LATE"
            );
        }

        return normalized;
    }

    private AttendanceResponse mapToResponse(Attendance attendance) {

        Student student = attendance.getStudent();
        TrainingSession session = attendance.getTrainingSession();

        String studentName = student.getFirstName()
                + " " + student.getLastName();

        return new AttendanceResponse(
                attendance.getId(),
                student.getId(),
                studentName,
                session.getId(),
                session.getSessionTitle(),
                attendance.getStatus(),
                attendance.getRemarks(),
                attendance.getMarkedAt()
        );
    }
}