package com.example.myapplication.models;

import java.util.List;

public class Meal {
    private int id;
    private String mealName;
    private String dayOfWeek;


    public Meal() {}

    public Meal(String mealName, String dayOfWeek) {
        this.mealName = mealName;
        this.dayOfWeek = dayOfWeek;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMealName() {
        return mealName;
    }

    public void setMealName(String mealName) {
        this.mealName = mealName;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

}
