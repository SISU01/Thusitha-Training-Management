package com.thusitha.backend.controller;

import com.thusitha.backend.dto.AttendanceRequest;
import com.thusitha.backend.dto.AttendanceResponse;
import com.thusitha.backend.dto.AttendanceSummaryResponse;
import com.thusitha.backend.service.AttendanceService;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping
    public ResponseEntity<AttendanceResponse> createAttendance(
            @Valid @RequestBody AttendanceRequest request
    ) {
        AttendanceResponse response =
                attendanceService.createAttendance(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<AttendanceResponse>> getAllAttendance(
            @PageableDefault(
                    size = 10,
                    sort = "id",
                    direction = Sort.Direction.DESC
            ) Pageable pageable
    ) {
        return ResponseEntity.ok(
                attendanceService.getAllAttendance(pageable)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<AttendanceResponse> getAttendanceById(
            @PathVariable Long id
    ) {
        return ResponseEntity.ok(
                attendanceService.getAttendanceById(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<AttendanceResponse> updateAttendance(
            @PathVariable Long id,
            @Valid @RequestBody AttendanceRequest request
    ) {
        return ResponseEntity.ok(
                attendanceService.updateAttendance(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAttendance(
            @PathVariable Long id
    ) {
        attendanceService.deleteAttendance(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/session/{sessionId}")
    public ResponseEntity<Page<AttendanceResponse>> getAttendanceBySession(
            @PathVariable Long sessionId,
            @PageableDefault(size = 10, sort = "id",
                    direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ResponseEntity.ok(
                attendanceService.getAttendanceBySession(
                        sessionId, pageable
                )
        );
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<Page<AttendanceResponse>> getAttendanceByStudent(
            @PathVariable Long studentId,
            @PageableDefault(size = 10, sort = "id",
                    direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ResponseEntity.ok(
                attendanceService.getAttendanceByStudent(
                        studentId, pageable
                )
        );
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Page<AttendanceResponse>> getAttendanceByStatus(
            @PathVariable String status,
            @PageableDefault(size = 10, sort = "id",
                    direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ResponseEntity.ok(
                attendanceService.getAttendanceByStatus(status, pageable)
        );
    }

    @GetMapping("/student/{studentId}/summary")
    public ResponseEntity<AttendanceSummaryResponse> getStudentAttendanceSummary(
            @PathVariable Long studentId
    ) {
        return ResponseEntity.ok(
                attendanceService.getStudentAttendanceSummary(studentId)
        );
    }
}