package com.example.wfhattendanceapp.ui.dashboard;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.wfhattendanceapp.data.local.AttendanceEntity;
import com.example.wfhattendanceapp.data.repository.AttendanceRepository;

import java.util.List;

public class DashboardViewModel extends AndroidViewModel {
    private final AttendanceRepository repository;
    private final LiveData<List<AttendanceEntity>> allAttendance;

    public DashboardViewModel(@NonNull Application application) {
        super(application);
        repository = new AttendanceRepository(application);
        allAttendance = repository.getAllAttendance();
    }

    public void markAttendance(String userId, double lat, double lng) {
        AttendanceEntity entity = new AttendanceEntity();
        entity.userId = userId;
        entity.timestamp = System.currentTimeMillis();
        entity.latitude = lat;
        entity.longitude = lng;
        repository.insert(entity);
    }

    public LiveData<List<AttendanceEntity>> getAllAttendance() {
        return allAttendance;
    }
}
