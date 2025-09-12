package com.example.wfhattendanceapp.ui.history;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.example.wfhattendanceapp.data.local.AttendanceEntity;
import com.example.wfhattendanceapp.data.repository.AttendanceRepository;

import java.util.List;

public class HistoryViewModel extends AndroidViewModel {
    private final AttendanceRepository repository;
    private final LiveData<List<AttendanceEntity>> allAttendance;

    public HistoryViewModel(@NonNull Application application) {
        super(application);
        repository = new AttendanceRepository(application);
        allAttendance = repository.getAllAttendance();
    }

    public LiveData<List<AttendanceEntity>> getAllAttendance() {
        return allAttendance;
    }
}
