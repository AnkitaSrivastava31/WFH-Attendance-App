package com.example.wfhattendanceapp.ui.history;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.wfhattendanceapp.R;
import com.example.wfhattendanceapp.data.local.AttendanceEntity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class HistoryActivity extends AppCompatActivity {

    private HistoryViewModel viewModel;
    private ListView attendanceListView;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        attendanceListView = findViewById(R.id.attendanceListView);
        viewModel = new ViewModelProvider(this).get(HistoryViewModel.class);

        viewModel.getAllAttendance().observe(this, attendanceEntities -> {
            List<String> attendanceStrings = new ArrayList<>();
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());

            for (AttendanceEntity entity : attendanceEntities) {
                String entry = "User: " + entity.userId +
                        "\nTime: " + dateFormat.format(entity.timestamp) +
                        "\nLat: " + entity.latitude +
                        "\nLng: " + entity.longitude;
                attendanceStrings.add(entry);
            }

            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_list_item_1,
                    attendanceStrings
            );
            attendanceListView.setAdapter(adapter);
        });
    }
}
