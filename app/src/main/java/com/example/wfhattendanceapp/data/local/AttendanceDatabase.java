package com.example.wfhattendanceapp.data.local;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {AttendanceEntity.class}, version = 1, exportSchema = false)
public abstract class AttendanceDatabase extends RoomDatabase {
    public abstract AttendanceDao attendanceDao();

    private static volatile AttendanceDatabase INSTANCE;

    public static AttendanceDatabase getDatabase(final Context context) {
        if (INSTANCE == null) {
            synchronized (AttendanceDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AttendanceDatabase.class,
                            "attendance_db"
                    ).build();
                }
            }
        }
        return INSTANCE;
    }
}
