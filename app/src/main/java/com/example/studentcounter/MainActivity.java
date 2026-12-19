
package com.example.studentcounter;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    EditText etStudentName, etStudentSection;
    Button btnSaveStudent;
    RecyclerView recyclerStudents;

    FirebaseFirestore db;
    StudentAdapter adapter;

    List<Map<String, Object>> studentList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etStudentName = findViewById(R.id.etStudentName);
        etStudentSection = findViewById(R.id.etStudentSection);
        btnSaveStudent = findViewById(R.id.btnSaveStudent);
        recyclerStudents = findViewById(R.id.recyclerStudents);

        recyclerStudents.setLayoutManager(
                new LinearLayoutManager(this));

        adapter = new StudentAdapter(studentList);
        recyclerStudents.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();

        loadStudents();

        btnSaveStudent.setOnClickListener(v -> saveStudent());
    }

    private void saveStudent() {

        String name = etStudentName.getText().toString().trim();
        String section = etStudentSection.getText().toString().trim();

        if (name.isEmpty() || section.isEmpty()) {
            Toast.makeText(this,
                    "Please enter student name and section",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        btnSaveStudent.setEnabled(false);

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

            Map<String, Object> counter = new HashMap<>();
            counter.put("nextNumber", nextNumber + 1);

            transaction.set(studentRef, student);
            transaction.set(counterRef, counter);

            return studentId;

        }).addOnSuccessListener(studentId -> {

            Toast.makeText(this,
                    studentId + " Saved Successfully!",
                    Toast.LENGTH_SHORT).show();

            etStudentName.setText("");
            etStudentSection.setText("");

            btnSaveStudent.setEnabled(true);
            loadStudents();

        }).addOnFailureListener(e -> {

            btnSaveStudent.setEnabled(true);

            Toast.makeText(this,
                    "Error: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();
        });
    }

    private void loadStudents() {

        db.collection("students")
                .get()
                .addOnSuccessListener(querySnapshot -> {

                    studentList.clear();

                    for (QueryDocumentSnapshot document : querySnapshot) {

                        Map<String, Object> student =
                                new HashMap<>(document.getData());

                        student.put("studentId", document.getId());

                        studentList.add(student);
                    }

                    adapter.notifyDataSetChanged();

                    if (studentList.isEmpty()) {
                        Toast.makeText(this,
                                "No students found",
                                Toast.LENGTH_SHORT).show();
                    }

                })
                .addOnFailureListener(e -> {

                    Toast.makeText(this,
                            "Unable to load students: " + e.getMessage(),
                            Toast.LENGTH_LONG).show();
                });
    }
}
