package com.example.myapplication.activities;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.adapters.MealPlannerAdapter;
import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.models.Meal;

import java.util.ArrayList;
import java.util.List;

public class MealPlannerActivity extends AppCompatActivity {
    private DatabaseHelper databaseHelper;
    private RecyclerView recyclerView;
    private MealPlannerAdapter adapter;
    private List<Meal> meals;

    private static final String[] DAYS_OF_WEEK = {
        "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_meal_planner);

        // Initialize database
        databaseHelper = new DatabaseHelper(this);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Meal Planner");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Initialize views
        recyclerView = findViewById(R.id.recycler_view_meals);
        Button btnAddMeal = findViewById(R.id.btn_add_meal);

        // Setup RecyclerView
        meals = new ArrayList<>();
        adapter = new MealPlannerAdapter(meals, this::onItemClick, this::onItemLongClick);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Setup click listeners
        btnAddMeal.setOnClickListener(v -> showAddMealDialog());

        // Load data
        loadMeals();
    }

    private void loadMeals() {
        // TODO: Implement loading meals from database
        meals.clear();
        // For now, add some sample meals
        meals.add(new Meal("Spaghetti Carbonara", "Monday"));
        meals.add(new Meal("Chicken Stir Fry", "Tuesday"));
        meals.add(new Meal("Vegetable Curry", "Wednesday"));
        adapter.notifyDataSetChanged();
    }

    private void showAddMealDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_add_meal, null);

        EditText etMealName = dialogView.findViewById(R.id.et_meal_name);
        Spinner spinnerDay = dialogView.findViewById(R.id.spinner_day);

        // Setup day spinner
        ArrayAdapter<String> dayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, DAYS_OF_WEEK);
        dayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDay.setAdapter(dayAdapter);

        builder.setView(dialogView)
                .setTitle("Add Meal")
                .setPositiveButton("Add", (dialog, which) -> {
                    String mealName = etMealName.getText().toString().trim();
                    String dayOfWeek = spinnerDay.getSelectedItem().toString();

                    if (mealName.isEmpty()) {
                        Toast.makeText(this, "Please enter meal name", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    Meal meal = new Meal(mealName, dayOfWeek);
                    // TODO: Save to database
                    meals.add(meal);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(this, "Meal added successfully", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null);

        builder.create().show();
    }

    private void onItemClick(Meal meal) {
        showEditMealDialog(meal);
    }

    private void onItemLongClick(Meal meal) {
        showDeleteConfirmDialog(meal);
    }

    private void showEditMealDialog(Meal meal) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_add_meal, null);

        EditText etMealName = dialogView.findViewById(R.id.et_meal_name);
        Spinner spinnerDay = dialogView.findViewById(R.id.spinner_day);

        // Pre-fill fields
        etMealName.setText(meal.getMealName());

        // Setup day spinner
        ArrayAdapter<String> dayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, DAYS_OF_WEEK);
        dayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDay.setAdapter(dayAdapter);

        // Set selected day
        int dayIndex = java.util.Arrays.asList(DAYS_OF_WEEK).indexOf(meal.getDayOfWeek());
        if (dayIndex >= 0) {
            spinnerDay.setSelection(dayIndex);
        }

        builder.setView(dialogView)
                .setTitle("Edit Meal")
                .setPositiveButton("Update", (dialog, which) -> {
                    String mealName = etMealName.getText().toString().trim();
                    String dayOfWeek = spinnerDay.getSelectedItem().toString();

                    if (mealName.isEmpty()) {
                        Toast.makeText(this, "Please enter meal name", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    meal.setMealName(mealName);
                    meal.setDayOfWeek(dayOfWeek);
                    // TODO: Update database
                    adapter.notifyDataSetChanged();
                    Toast.makeText(this, "Meal updated successfully", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null);

        builder.create().show();
    }

    private void showDeleteConfirmDialog(Meal meal) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Meal")
                .setMessage("Are you sure you want to delete '" + meal.getMealName() + "'?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    meals.remove(meal);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(this, "Meal deleted successfully", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.meal_planner_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        
        if (id == android.R.id.home) {
            onBackPressed();
            return true;
        } else if (id == R.id.action_generate_list) {
            generateGroceryList();
            return true;
        }
        
        return super.onOptionsItemSelected(item);
    }

    private void generateGroceryList() {
        // TODO: Implement generating grocery list from meal ingredients
        Toast.makeText(this, "Generating grocery list from meals...", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadMeals();
    }
}
