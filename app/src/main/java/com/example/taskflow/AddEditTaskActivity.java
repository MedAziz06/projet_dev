package com.example.taskflow;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.taskflow.models.Task;
import com.example.taskflow.repositories.TaskRepository;

import java.util.HashMap;

public class AddEditTaskActivity extends AppCompatActivity {

    EditText etTitle, etDescription;
    Button btnSave;
    TaskRepository repo;

    String taskId = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_task);

        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        btnSave = findViewById(R.id.btnSave);

        repo = new TaskRepository();

        if (getIntent().hasExtra("taskId")) {
            taskId = getIntent().getStringExtra("taskId");
            etTitle.setText(getIntent().getStringExtra("title"));
            etDescription.setText(getIntent().getStringExtra("description"));
        }

        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString();
            String desc = etDescription.getText().toString();

            if (title.isEmpty()) {
                Toast.makeText(this, "Titre obligatoire", Toast.LENGTH_SHORT).show();
                return;
            }

            if (taskId.isEmpty()) {
                Task t = new Task(title, desc, System.currentTimeMillis());
                repo.addTask(t);
            } else {
                HashMap<String, Object> map = new HashMap<>();
                map.put("title", title);
                map.put("description", desc);
                map.put("updatedAt", System.currentTimeMillis());
                repo.updateTask(taskId, map);
            }

            finish();
        });
    }
}
