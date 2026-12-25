package com.thusitha.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class TrainingSessionRequest {

    @NotBlank(message = "Session title is required")
    @Size(max = 150, message = "Session title cannot exceed 150 characters")
    private String sessionTitle;

    @NotNull(message = "Batch ID is required")
    private Long batchId;

    @NotNull(message = "Instructor ID is required")
    private Long instructorId;

    @NotNull(message = "Classroom ID is required")
    private Long classroomId;

    @NotNull(message = "Start date and time are required")
    private LocalDateTime startDateTime;

    @NotNull(message = "End date and time are required")
    private LocalDateTime endDateTime;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;

    @Pattern(
            regexp = "SCHEDULED|COMPLETED|CANCELLED",
            message = "Status must be SCHEDULED, COMPLETED or CANCELLED"
    )
    private String status = "SCHEDULED";

    public String getSessionTitle() {
        return sessionTitle;
    }

    public void setSessionTitle(String sessionTitle) {
        this.sessionTitle = sessionTitle;
    }

    public Long getBatchId() {
        return batchId;
    }

    public void setBatchId(Long batchId) {
        this.batchId = batchId;
    }

    public Long getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(Long instructorId) {
        this.instructorId = instructorId;
    }

    public Long getClassroomId() {
        return classroomId;
    }

    public void setClassroomId(Long classroomId) {
        this.classroomId = classroomId;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public void setStartDateTime(LocalDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public void setEndDateTime(LocalDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}