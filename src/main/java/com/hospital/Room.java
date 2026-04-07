package com.hospital;

public class Room {
    private int id;
    private String roomNumber;
    private int wardId;
    private boolean occupied;

    public Room() {}

    public Room(int id, String roomNumber, int wardId, boolean occupied) {
        this.id = id;
        this.roomNumber = roomNumber;
        this.wardId = wardId;
        this.occupied = occupied;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public int getWardId() { return wardId; }
    public void setWardId(int wardId) { this.wardId = wardId; }

    public boolean isOccupied() { return occupied; }
    public void setOccupied(boolean occupied) { this.occupied = occupied; }
}