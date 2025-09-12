package com.example.wfhattendanceapp.data.remote;

import com.example.wfhattendanceapp.data.model.Attendance;
import com.example.wfhattendanceapp.data.model.User;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;

import java.util.HashMap;
import java.util.Map;

public class FirebaseService {

    private final FirebaseFirestore firestore;
    private final CollectionReference attendanceRef;
    private final CollectionReference userRef;

    public FirebaseService() {
        firestore = FirebaseFirestore.getInstance();
        attendanceRef = firestore.collection("attendance");
        userRef = firestore.collection("users");
    }

    // Add attendance record
    public void addAttendance(Attendance attendance, OnCompleteListener listener) {
        attendanceRef.add(attendance)
                .addOnSuccessListener(documentReference -> listener.onSuccess())
                .addOnFailureListener(e -> listener.onFailure(e));
    }

    // Update user data or add new user
    public void addOrUpdateUser(User user, OnCompleteListener listener) {
        userRef.document(user.getUserId())
                .set(user, SetOptions.merge())
                .addOnSuccessListener(aVoid -> listener.onSuccess())
                .addOnFailureListener(e -> listener.onFailure(e));
    }

    // Optional interface for callback
    public interface OnCompleteListener {
        void onSuccess();
        void onFailure(Exception e);
    }
}