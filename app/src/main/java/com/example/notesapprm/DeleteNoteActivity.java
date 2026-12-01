package com.example.notesapprm;

import android.os.Bundle;
import android.content.SharedPreferences;
import android.util.Log;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class DeleteNoteActivity extends AppCompatActivity {

    Spinner spinnerNotes;
    Button btnDelete;
    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_note);
        Log.d("DeleteNoteActivity", "onCreate");

        spinnerNotes = findViewById(R.id.spinnerNotes);
        btnDelete = findViewById(R.id.btnDelete);

        preferences = getSharedPreferences("Notes", MODE_PRIVATE);

        loadNotes();

        btnDelete.setOnClickListener(v -> deleteNote());
    }

    private void loadNotes() {
        Log.d("DeleteNoteActivity", "loadNotes");

        ArrayList<String> names = new ArrayList<>(
                preferences.getAll().keySet());

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, names);

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item);

        spinnerNotes.setAdapter(adapter);
    }

    private void deleteNote() {
        Log.d("DeleteNoteActivity", "deleteNote");

        if (spinnerNotes.getSelectedItem() == null) {
            Toast.makeText(this, "Nėra užrašų",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        String name = spinnerNotes.getSelectedItem().toString();

        preferences.edit().remove(name).apply();

        Toast.makeText(this, "Užrašas ištrintas",
                Toast.LENGTH_SHORT).show();

        finish();
    }
}