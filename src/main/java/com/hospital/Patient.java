package com.hospital;

public class Patient {
    private int id;
    private String name;
    private int age;
    private String gender;
    private int doctorId;
    private int wardId;
    private int roomId;
    private int departmentId;

    public Patient() {}

    public Patient(int id, String name, int age, String gender, int doctorId, int wardId, int roomId, int departmentId) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.doctorId = doctorId;
        this.wardId = wardId;
        this.roomId = roomId;
        this.departmentId = departmentId;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }

    public int getWardId() { return wardId; }
    public void setWardId(int wardId) { this.wardId = wardId; }

    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }

    public int getDepartmentId() { return departmentId; }
    public void setDepartmentId(int departmentId) { this.departmentId = departmentId; }
}