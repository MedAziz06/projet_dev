package com.example.taskflow;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskflow.adapters.TaskAdapter;
import com.example.taskflow.models.Task;
import com.example.taskflow.repositories.TaskRepository;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.DocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TaskAdapter adapter;
    FloatingActionButton fabAdd;
    TaskRepository repo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerTasks);
        fabAdd = findViewById(R.id.fabAdd);

        adapter = new TaskAdapter(new ArrayList<>(), this);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        repo = new TaskRepository();

        repo.getAllTasks().addOnSuccessListener(query -> {
            List<Task> tasks = new ArrayList<>();
            for (DocumentSnapshot d : query.getDocuments()) {
                Task t = d.toObject(Task.class);
                t.setId(d.getId());
                tasks.add(t);
            }
            adapter.updateList(tasks);
        });

        fabAdd.setOnClickListener(v ->
                startActivity(new Intent(this, AddEditTaskActivity.class)));
    }
}
