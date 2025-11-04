package com.example.lesson_28_10_2025;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedList;

public class CreatureDB extends SQLiteOpenHelper {

    private Context context;

    public CreatureDB(Context context){
        super(context, "creatures.db", null, 1);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(context.getString(R.string.create_table));
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

    }

    public void addCreature(Creature c){
        SQLiteDatabase db = getWritableDatabase();
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        Object[] args = {c.getName(), fmt.format(c.getbDay())};
        db.execSQL(context.getString(R.string.add_creature), args);
    }

    public void updateCreature(Creature c){
        SQLiteDatabase db = getWritableDatabase();
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        Object[] args = {c.getName(), fmt.format(c.getbDay()), c.getId()};
        db.execSQL(context.getString(R.string.update_creatures), args);
    }

    public LinkedList<Creature> getAll() throws ParseException {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cur = db.rawQuery(context.getString(R.string.read_creatures), null);
        LinkedList<Creature> list = new LinkedList<>();
        SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd");
        while(cur.moveToNext()){
            String name = cur.getString(0);
            String date = cur.getString(1);
            int id = cur.getInt(2);
            Date bday = fmt.parse(date);
            list.add(new Creature(name, bday, id));
        }
        return list;
    }
}
