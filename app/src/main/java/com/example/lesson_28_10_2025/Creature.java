package com.example.lesson_28_10_2025;

import java.io.Serializable;
import java.util.Date;

public class Creature implements Serializable {
    private int id;
    private String name;
    private Date bDay;



    public Creature(String name, Date bDay){
        this.name = name;
        this.bDay = bDay;
    }

    public Creature(String name, Date bDay, int id){
        this(name, bDay);
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getbDay() {
        return bDay;
    }

    public void setbDay(Date bDay) {
        this.bDay = bDay;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
