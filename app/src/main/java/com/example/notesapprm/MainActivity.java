package com.example.notesapprm;

import android.os.Bundle;
import android.content.Intent;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import java.util.ArrayList;
import java.util.Map;

public class MainActivity extends AppCompatActivity {
    ListView listNotes;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d("MainActivity", "onCreate");

        listNotes = findViewById(R.id.listNotes);
    }
    private void loadNotes() {
        Log.d("MainActivity", "loadNotes");

        SharedPreferences preferences = getSharedPreferences("Notes", MODE_PRIVATE);

        Map<String, ?> savedNotes = preferences.getAll();

        ArrayList<String> notes = new ArrayList<>();

        for (String name : savedNotes.keySet()) {
            String content = preferences.getString(name, "");

            notes.add(name + "\n" + content);
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, notes);

        listNotes.setAdapter(adapter);
    }
    @Override
    protected void onResume() {
        super.onResume();
        Log.d("MainActivity", "onResume");

        loadNotes();
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        Log.d("MainActivity", "onCreateOptionsMenu");
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        Log.d("MainActivity", "onOptionsItemSelected");

        if (item.getItemId() == R.id.menuAdd) {
            Intent intent = new Intent(this, AddNoteActivity.class);
            startActivity(intent);
            return true;
        }

        if (item.getItemId() == R.id.menuDelete) {
            Intent intent = new Intent(this, DeleteNoteActivity.class);
            startActivity(intent);
            return true;
        }


        return super.onOptionsItemSelected(item);
    }
}