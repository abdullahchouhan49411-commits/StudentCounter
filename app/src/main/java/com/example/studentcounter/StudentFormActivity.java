
package com.example.studentcounter;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class StudentFormActivity extends AppCompatActivity {

    EditText etStudentName, etStudentSection;
    Button btnSaveStudent;
    FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_form);

        etStudentName = findViewById(R.id.etStudentName);
        etStudentSection = findViewById(R.id.etStudentSection);
        btnSaveStudent = findViewById(R.id.btnSaveStudent);

        db = FirebaseFirestore.getInstance();

        btnSaveStudent.setOnClickListener(v -> {

            String name = etStudentName.getText().toString().trim();
            String section = etStudentSection.getText().toString().trim();

            if (name.isEmpty() || section.isEmpty()) {
                Toast.makeText(this,
                        "Please enter student details",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            DocumentReference counterRef =
                    db.collection("counters").document("studentCounter");

            db.runTransaction(transaction -> {

                DocumentSnapshot snapshot = transaction.get(counterRef);

                Long savedNumber = snapshot.getLong("nextNumber");
                long nextNumber = savedNumber == null ? 1 : savedNumber;

                String studentId = String.format(
                        Locale.US, "Student-%02d", nextNumber);

                DocumentReference studentRef =
                        db.collection("students").document(studentId);

                Map<String, Object> student = new HashMap<>();
                student.put("name", name);
                student.put("section", section);

                transaction.set(studentRef, student);

                Map<String, Object> counter = new HashMap<>();
                counter.put("nextNumber", nextNumber + 1);

                transaction.set(counterRef, counter);

                return studentId;

            }).addOnSuccessListener(studentId -> {

                Toast.makeText(this,
                        studentId + " Saved Successfully!",
                        Toast.LENGTH_SHORT).show();

                etStudentName.setText("");
                etStudentSection.setText("");

            }).addOnFailureListener(e ->
                    Toast.makeText(this,
                            "Error: " + e.getMessage(),
                            Toast.LENGTH_LONG).show());
        });
    }
}
