package com.example.wfhattendanceapp.data.model;

public class Attendance {
    private String userId;
    private long timestamp;
    private double latitude;
    private double longitude;

    public Attendance() {
        // Default constructor required for Firebase or other serializers
    }

    public Attendance(String userId, long timestamp, double latitude, double longitude) {
        this.userId = userId;
        this.timestamp = timestamp;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }
}
