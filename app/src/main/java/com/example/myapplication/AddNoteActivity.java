package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddNoteActivity extends AppCompatActivity {

    private EditText editTitle, editContent;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);

        editTitle = findViewById(R.id.edit_title);
        editContent = findViewById(R.id.edit_content);
        Button btnSave = findViewById(R.id.btn_save);

        btnSave.setOnClickListener(v -> {
            String title = editTitle.getText().toString().trim();
            String content = editContent.getText().toString().trim();

            if (TextUtils.isEmpty(title) && TextUtils.isEmpty(content)) {
                Toast.makeText(this, "Please enter something", Toast.LENGTH_SHORT).show();
                return;
            }

            long ts = System.currentTimeMillis();

            // Create Note object and send back
            Note note = new Note(title, content, ts);

            Intent data = new Intent();
            data.putExtra("new_note", note);  // Note is Serializable
            setResult(RESULT_OK, data);
            finish(); // close AddNoteActivity and go back
        });
    }
}
