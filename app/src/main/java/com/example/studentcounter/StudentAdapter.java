
package com.example.studentcounter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Map;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private final List<Map<String, Object>> studentList;

    public StudentAdapter(List<Map<String, Object>> studentList) {
        this.studentList = studentList;
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_2, parent, false);

        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull StudentViewHolder holder, int position) {

        Map<String, Object> student = studentList.get(position);

        Object studentId = student.get("studentId");
        Object name = student.get("name");
        Object section = student.get("section");

        holder.name.setText(
                "ID: " + (studentId != null ? studentId : "N/A")
                        + " | Name: " + (name != null ? name : "N/A")
        );

        holder.section.setText(
                "Section: " + (section != null ? section : "N/A")
        );
    }

    @Override
    public int getItemCount() {
        return studentList.size();
    }

    static class StudentViewHolder extends RecyclerView.ViewHolder {

        TextView name, section;

        StudentViewHolder(@NonNull View itemView) {
            super(itemView);

            name = itemView.findViewById(android.R.id.text1);
            section = itemView.findViewById(android.R.id.text2);
        }
    }
}
