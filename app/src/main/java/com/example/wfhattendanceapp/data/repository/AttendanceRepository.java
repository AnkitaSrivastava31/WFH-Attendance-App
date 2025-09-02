package com.example.wfhattendanceapp.data.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.wfhattendanceapp.data.local.AttendanceDao;
import com.example.wfhattendanceapp.data.local.AttendanceDatabase;
import com.example.wfhattendanceapp.data.local.AttendanceEntity;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AttendanceRepository {
    private final AttendanceDao attendanceDao;
    private final LiveData<List<AttendanceEntity>> allAttendance;
    private final ExecutorService executorService;

    public AttendanceRepository(Application application) {
        AttendanceDatabase db = AttendanceDatabase.getDatabase(application);
        attendanceDao = db.attendanceDao();
        allAttendance = attendanceDao.getAllAttendance();
        executorService = Executors.newSingleThreadExecutor();
    }

    public void insert(AttendanceEntity entity) {
        executorService.execute(() -> attendanceDao.insert(entity));
    }

    public LiveData<List<AttendanceEntity>> getAllAttendance() {
        return allAttendance;
    }
}
