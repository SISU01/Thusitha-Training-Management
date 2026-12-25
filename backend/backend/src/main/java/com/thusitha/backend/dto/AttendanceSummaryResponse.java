package com.thusitha.backend.dto;

public class AttendanceSummaryResponse {

    private Long studentId;
    private String studentName;

    private long totalSessions;
    private long presentCount;
    private long absentCount;
    private long lateCount;

    private double attendancePercentage;

    public AttendanceSummaryResponse(
            Long studentId,
            String studentName,
            long totalSessions,
            long presentCount,
            long absentCount,
            long lateCount,
            double attendancePercentage
    ) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.totalSessions = totalSessions;
        this.presentCount = presentCount;
        this.absentCount = absentCount;
        this.lateCount = lateCount;
        this.attendancePercentage = attendancePercentage;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public long getTotalSessions() {
        return totalSessions;
    }

    public long getPresentCount() {
        return presentCount;
    }

    public long getAbsentCount() {
        return absentCount;
    }

    public long getLateCount() {
        return lateCount;
    }

    public double getAttendancePercentage() {
        return attendancePercentage;
    }
}