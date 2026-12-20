
package com.thusitha.backend.dto;

import java.math.BigDecimal;

public class CourseResponse {

    private Long id;
    private String courseName;
    private String courseCode;
    private String description;
    private Integer duration;
    private BigDecimal fee;
    private String status;

    public CourseResponse(Long id, String courseName,
                          String courseCode, String description,
                          Integer duration, BigDecimal fee,
                          String status) {
        this.id = id;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.description = description;
        this.duration = duration;
        this.fee = fee;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getDescription() {
        return description;
    }

    public Integer getDuration() {
        return duration;
    }

    public BigDecimal getFee() {
        return fee;
    }

    public String getStatus() {
        return status;
    }
}
