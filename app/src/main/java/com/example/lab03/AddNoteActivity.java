package com.example.lab03;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Date;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class AddNoteActivity extends AppCompatActivity {

    Button submitButton;
    EditText title,textContent,userInput;
    TextView display;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        submitButton = findViewById(R.id.button3);
        title = findViewById(R.id.editTextText);
        textContent = findViewById(R.id.editTextText2);
        display = findViewById(R.id.textView6);
        userInput = findViewById(R.id.editTextText3);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // get data from user (EditText)
                String string0fTitle = title.getText().toString();
                String string0fContent = textContent.getText().toString();
                String string0fUser = userInput.getText().toString();
                Date currentDate = new Date();

                //create User
                User user = new User();
                user.setUsername(string0fUser);

                //create data in TextNote class
                TextNote note = new TextNote();
                note.setTitle(string0fTitle); //note.title = string0fTitle;
                note.setTextContent(string0fContent); //note.textContent = string0fContent;
                note.createdDate = currentDate;
                note.setOwner(user);

                //show data
                display.setText(note.display());

                //OOP -> entity
                NoteEntity entity = NoteMapper.toEntity(note);

                //add data to db
                Context context = view.getContext();
                Executors.newSingleThreadExecutor().execute(() -> {
                    AppDatabase.getInstance(context).noteDao().insert(entity);
                });
            }
        });
    }
}