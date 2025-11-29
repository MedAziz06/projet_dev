package com.example.taskflow.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskflow.AddEditTaskActivity;
import com.example.taskflow.R;
import com.example.taskflow.models.Task;
import com.example.taskflow.repositories.TaskRepository;

import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.ViewHolder> {

    List<Task> list;
    Context ctx;
    TaskRepository repo;

    public TaskAdapter(List<Task> list, Context ctx) {
        this.list = list;
        this.ctx = ctx;
        repo = new TaskRepository();
    }

    public void updateList(List<Task> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(
                LayoutInflater.from(ctx).inflate(R.layout.item_task, parent, false)
        );
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        Task t = list.get(pos);

        h.tvTitle.setText(t.getTitle());

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        h.tvDate.setText(sdf.format(t.getCreatedAt()));

        h.cbDone.setChecked(t.isDone());

        h.cbDone.setOnClickListener(v -> {
            HashMap<String, Object> map = new HashMap<>();
            map.put("done", h.cbDone.isChecked());
            repo.updateTask(t.getId(), map);
        });

        h.btnDelete.setOnClickListener(v ->
                repo.deleteTask(t.getId()));

        h.btnEdit.setOnClickListener(v -> {
            Intent i = new Intent(ctx, AddEditTaskActivity.class);
            i.putExtra("taskId", t.getId());
            i.putExtra("title", t.getTitle());
            i.putExtra("description", t.getDescription());
            ctx.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDate;
        CheckBox cbDone;
        ImageButton btnEdit, btnDelete;

        public ViewHolder(@NonNull View v) {
            super(v);
            tvTitle = v.findViewById(R.id.tvTitle);
            tvDate = v.findViewById(R.id.tvDate);
            cbDone = v.findViewById(R.id.cbDone);
            btnEdit = v.findViewById(R.id.btnEdit);
            btnDelete = v.findViewById(R.id.btnDelete);
        }
    }
}
