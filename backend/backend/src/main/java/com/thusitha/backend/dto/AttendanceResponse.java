package com.thusitha.backend.dto;

import java.time.LocalDateTime;

public class AttendanceResponse {

    private Long id;

    private Long studentId;
    private String studentName;

    private Long trainingSessionId;
    private String sessionTitle;

    private String status;
    private String remarks;
    private LocalDateTime markedAt;

    public AttendanceResponse(
            Long id,
            Long studentId,
            String studentName,
            Long trainingSessionId,
            String sessionTitle,
            String status,
            String remarks,
            LocalDateTime markedAt
    ) {
        this.id = id;
        this.studentId = studentId;
        this.studentName = studentName;
        this.trainingSessionId = trainingSessionId;
        this.sessionTitle = sessionTitle;
        this.status = status;
        this.remarks = remarks;
        this.markedAt = markedAt;
    }

    public Long getId() {
        return id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public Long getTrainingSessionId() {
        return trainingSessionId;
    }

    public String getSessionTitle() {
        return sessionTitle;
    }

    public String getStatus() {
        return status;
    }

    public String getRemarks() {
        return remarks;
    }

    public LocalDateTime getMarkedAt() {
        return markedAt;
    }
}