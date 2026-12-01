package com.example.notesapprm;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;

public class AddNoteActivity extends AppCompatActivity {

    EditText txtName;
    EditText txtContent;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);
        Log.d("AddNoteActivity", "onCreate");

        txtName = findViewById(R.id.txtName);
        txtContent = findViewById(R.id.txtContent);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> saveNote());
    }

    private void saveNote() {
        Log.d("AddNoteActivity", "saveNote");

        String name = txtName.getText().toString().trim();
        String content = txtContent.getText().toString().trim();

        if (name.isEmpty()) {
            txtName.setError("Įveskite pavadinimą");
            return;
        }

        if (content.isEmpty()) {
            txtContent.setError("Įveskite turinį");
            return;
        }

        SharedPreferences preferences = getSharedPreferences("Notes", MODE_PRIVATE);

        if (preferences.contains(name)) {
            txtName.setError("Toks užrašas jau egzistuoja");
            return;
        }

        SharedPreferences.Editor editor = preferences.edit();
        editor.putString(name, content);
        editor.apply();

        Toast.makeText(this, "Užrašas išsaugotas",
                Toast.LENGTH_SHORT).show();

        finish();
    }}