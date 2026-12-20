
package com.thusitha.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class EnrollmentResponse {

    private Long id;

    private Long studentId;
    private String studentName;

    private Long courseId;
    private String courseName;
    private String courseCode;

    private LocalDate enrollmentDate;
    private String status;

    private BigDecimal totalFee;
    private BigDecimal paidAmount;
    private BigDecimal balance;

    public EnrollmentResponse(
            Long id,
            Long studentId,
            String studentName,
            Long courseId,
            String courseName,
            String courseCode,
            LocalDate enrollmentDate,
            String status,
            BigDecimal totalFee,
            BigDecimal paidAmount,
            BigDecimal balance
    ) {
        this.id = id;
        this.studentId = studentId;
        this.studentName = studentName;
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
        this.totalFee = totalFee;
        this.paidAmount = paidAmount;
        this.balance = balance;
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

    public Long getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public String getStatus() {
        return status;
    }

    public BigDecimal getTotalFee() {
        return totalFee;
    }

    public BigDecimal getPaidAmount() {
        return paidAmount;
    }

    public BigDecimal getBalance() {
        return balance;
    }
}

