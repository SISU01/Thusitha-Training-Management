package com.thusitha.backend.dto;

import java.time.LocalDateTime;

public class TrainingSessionResponse {

    private Long id;
    private String sessionTitle;

    private Long batchId;
    private String batchName;

    private Long instructorId;
    private String instructorName;

    private Long classroomId;
    private String classroomName;

    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;

    private String description;
    private String status;

    public TrainingSessionResponse(
            Long id,
            String sessionTitle,
            Long batchId,
            String batchName,
            Long instructorId,
            String instructorName,
            Long classroomId,
            String classroomName,
            LocalDateTime startDateTime,
            LocalDateTime endDateTime,
            String description,
            String status
    ) {
        this.id = id;
        this.sessionTitle = sessionTitle;
        this.batchId = batchId;
        this.batchName = batchName;
        this.instructorId = instructorId;
        this.instructorName = instructorName;
        this.classroomId = classroomId;
        this.classroomName = classroomName;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
        this.description = description;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getSessionTitle() {
        return sessionTitle;
    }

    public Long getBatchId() {
        return batchId;
    }

    public String getBatchName() {
        return batchName;
    }

    public Long getInstructorId() {
        return instructorId;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public Long getClassroomId() {
        return classroomId;
    }

    public String getClassroomName() {
        return classroomName;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }
}