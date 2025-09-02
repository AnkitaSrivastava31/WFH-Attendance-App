package com.example.wfhattendanceapp.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface AttendanceDao {
    @Insert
    void insert(AttendanceEntity attendance);

    @Query("SELECT * FROM attendance ORDER BY timestamp DESC")
    LiveData<List<AttendanceEntity>> getAllAttendance();
}
