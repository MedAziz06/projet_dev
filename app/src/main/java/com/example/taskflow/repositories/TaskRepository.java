package com.example.taskflow.repositories;

import com.example.taskflow.models.Task;
import com.example.taskflow.services.FirebaseService;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.QuerySnapshot;
import java.util.HashMap;

public class TaskRepository {
    private CollectionReference tasksRef;

    public TaskRepository() {
        String uid = FirebaseService.getInstance().getAuth().getCurrentUser().getUid();
        tasksRef = FirebaseService.getInstance().getDb().collection("users").document(uid).collection("tasks");
    }

    public com.google.android.gms.tasks.Task<Void> addTask(Task task) {
        return tasksRef.document().set(task);
    }

    public com.google.android.gms.tasks.Task<Void> updateTask(String id, HashMap<String,Object> updates) {
        return tasksRef.document(id).update(updates);
    }

    public com.google.android.gms.tasks.Task<Void> deleteTask(String id) {
        return tasksRef.document(id).delete();
    }

    public com.google.android.gms.tasks.Task<QuerySnapshot> getAllTasks() {
        return tasksRef.orderBy("createdAt").get();
    }
}
