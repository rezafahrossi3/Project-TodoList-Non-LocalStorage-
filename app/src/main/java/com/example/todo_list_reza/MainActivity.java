package com.example.todo_list_reza;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText inputTask;
    Button addButton;
    RecyclerView recyclerView;
    ArrayList<Task> taskList;
    TaskAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputTask = findViewById(R.id.input_task);
        addButton = findViewById(R.id.add_button);
        recyclerView = findViewById(R.id.recycler_view);

        taskList = new ArrayList<>();
        adapter = new TaskAdapter(taskList, position -> {
            taskList.remove(position);
            adapter.notifyItemRemoved(position);
            Toast.makeText(this, "Tugas dihapus", Toast.LENGTH_SHORT).show();
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        addButton.setOnClickListener(v -> {
            String title = inputTask.getText().toString().trim();
            if (!title.isEmpty()) {
                taskList.add(new Task(title));
                adapter.notifyItemInserted(taskList.size() - 1);
                inputTask.setText("");
            } else {
                Toast.makeText(this, "Masukkan tugas terlebih dahulu", Toast.LENGTH_SHORT).show();
            }
        });
    }
}