package com.informatika.todolistalvian;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.informatika.todolistalvian.model.DataManager;
import com.informatika.todolistalvian.model.Task;

public class AddTaskActivity extends AppCompatActivity {

    private EditText edtTask, edtDeadline;
    private Button btnSave;
    private int editIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        edtTask = findViewById(R.id.edtTask);
        edtDeadline = findViewById(R.id.edtDeadline);
        btnSave = findViewById(R.id.btnSave);

        editIndex = getIntent().getIntExtra("edit_index", -1);

        if (editIndex >= 0) {
            Task existingTask = DataManager.taskList.get(editIndex);
            edtTask.setText(existingTask.getTitle());
            edtDeadline.setText(existingTask.getDeadline());
        }

        btnSave.setOnClickListener(v -> {
            String title = edtTask.getText().toString();
            String deadline = edtDeadline.getText().toString();

            if (title.isEmpty() || deadline.isEmpty()) {
                Toast.makeText(this, "Isi semua kolom!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (editIndex >= 0) {
                Task task = DataManager.taskList.get(editIndex);
                task.setTitle(title);
                task.setDeadline(deadline);
                Toast.makeText(this, "Tugas diperbarui!", Toast.LENGTH_SHORT).show();
            } else {
                DataManager.taskList.add(new Task(title, deadline));
                Toast.makeText(this, "Tugas ditambahkan!", Toast.LENGTH_SHORT).show();
            }

            finish();
        });
    }
}
