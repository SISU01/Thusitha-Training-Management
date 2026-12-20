
package com.thusitha.backend.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class CourseRequest {

    @NotBlank(message = "Course name is required")
    @Size(max = 150)
    private String courseName;

    @NotBlank(message = "Course code is required")
    @Size(max = 50)
    private String courseCode;

    @Size(max = 1000)
    private String description;

    @NotNull(message = "Duration is required")
    @Positive(message = "Duration must be greater than zero")
    private Integer duration;

    @NotNull(message = "Course fee is required")
    @DecimalMin(value = "0.0", message = "Fee cannot be negative")
    private BigDecimal fee;

    @Pattern(regexp = "ACTIVE|INACTIVE",
            message = "Status must be ACTIVE or INACTIVE")
    private String status = "ACTIVE";

    // Getters and Setters

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public BigDecimal getFee() {
        return fee;
    }

    public void setFee(BigDecimal fee) {
        this.fee = fee;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
