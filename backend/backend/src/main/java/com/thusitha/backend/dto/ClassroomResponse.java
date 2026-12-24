package com.thusitha.backend.dto;

public class ClassroomResponse {

    private Long id;
    private String roomCode;
    private String classroomName;
    private String location;
    private Integer capacity;
    private String status;

    public ClassroomResponse(
            Long id,
            String roomCode,
            String classroomName,
            String location,
            Integer capacity,
            String status
    ) {
        this.id = id;
        this.roomCode = roomCode;
        this.classroomName = classroomName;
        this.location = location;
        this.capacity = capacity;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getRoomCode() {
        return roomCode;
    }

    public String getClassroomName() {
        return classroomName;
    }

    public String getLocation() {
        return location;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public String getStatus() {
        return status;
    }
}