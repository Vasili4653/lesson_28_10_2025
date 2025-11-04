package com.example.lesson_28_10_2025;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class EditCreatureActivity extends AppCompatActivity {

    private Creature creatureToEdit = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_creature);
        CreatureDB db = new CreatureDB(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        EditText name = findViewById(R.id.name);
        CalendarView calendar = findViewById(R.id.calendar);
        Button saveBtn = findViewById(R.id.saveBtn);
        final Date bday = new Date();
        calendar.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
            Calendar c = new GregorianCalendar();
            c.set(year, month, dayOfMonth, 0, 0, 0);
            bday.setTime(c.getTime().getTime());
        });

        Intent intent = getIntent();

        if(intent.hasExtra("creature")){
            creatureToEdit = intent
                    .getSerializableExtra("creature", Creature.class);
            calendar.setDate(creatureToEdit.getbDay().getTime());
            name.setText(creatureToEdit.getName());
            bday.setTime(creatureToEdit.getbDay().getTime());
        }

        toolbar.setNavigationOnClickListener((l) -> {
            finish();
        });
        saveBtn.setOnClickListener((b) -> {
            String nameStr = name.getText().toString();
            if(creatureToEdit == null){
                Creature c = new Creature(nameStr, bday);
                db.addCreature(c);
            } else {
                creatureToEdit.setName(nameStr);
                creatureToEdit.setbDay(bday);
                db.updateCreature(creatureToEdit);
            }
            setResult(75);
            finish();
        });
    }
}