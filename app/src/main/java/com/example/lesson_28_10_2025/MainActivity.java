package com.example.lesson_28_10_2025;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.zip.Inflater;

public class MainActivity extends AppCompatActivity {

    private CreatureDB db;

    private LinearLayout list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        list = findViewById(R.id.list);
        FloatingActionButton addBtn = findViewById(R.id.add_btn);
        addBtn.setOnClickListener((b) -> {
            Intent intent = new Intent(this, EditCreatureActivity.class);
            startActivityForResult(intent, 16);
        });
        db = new CreatureDB(this);
        showCreatures();
    }

    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        showCreatures();
    }
    private void showCreatures() {
        LinkedList<Creature> creatures;
        try {
            creatures = db.getAll();
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        SimpleDateFormat fmt = new SimpleDateFormat("dd/MM/yyyy");
        list.removeAllViews();
        for (Creature c : creatures) {
            View v = getLayoutInflater().inflate(R.layout.list_item, null);
            v.setOnClickListener((view) -> {
                Intent intent = new Intent(this, EditCreatureActivity.class);
                intent.putExtra("creature", c);
                startActivityForResult(intent, 16);
            });
            TextView name = v.findViewById(R.id.name);
            TextView bday = v.findViewById(R.id.bday);
            name.setText(c.getName());
            bday.setText(fmt.format(c.getbDay()));
            list.addView(v);
        }
    }
}