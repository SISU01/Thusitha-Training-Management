package com.thusitha.backend.dto;

import java.time.LocalDate;

public class BatchResponse {

    private Long id;
    private String batchName;
    private Long courseId;
    private String courseName;
    private String courseCode;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;

    public BatchResponse(
            Long id,
            String batchName,
            Long courseId,
            String courseName,
            String courseCode,
            LocalDate startDate,
            LocalDate endDate,
            String status
    ) {
        this.id = id;
        this.batchName = batchName;
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getBatchName() {
        return batchName;
    }

    public Long getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getStatus() {
        return status;
    }
}
