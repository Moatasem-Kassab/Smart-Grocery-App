package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.myapplication.activities.SettingsPage;
import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.activities.GroceryListActivity;
import com.example.myapplication.activities.PantryActivity;
import com.example.myapplication.activities.MealPlannerActivity;
import com.example.myapplication.activities.OffersActivity;

public class MainActivity extends AppCompatActivity {
    private DatabaseHelper databaseHelper;
    private TextView tvTotalItems, tvLowStock, tvExpiringSoon;
    public static int threshold = 1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        // Initialize database
        databaseHelper = new DatabaseHelper(this);
        
        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Smart Grocery Manager");
        
        // Initialize views
        initializeViews();
        setupClickListeners();
        updateDashboardStats();
    }

    private void initializeViews() {
        tvTotalItems = findViewById(R.id.tv_total_items);
        tvLowStock = findViewById(R.id.tv_low_stock);
        tvExpiringSoon = findViewById(R.id.tv_expiring_soon);
    }

    private void setupClickListeners() {
        Button btnGroceryList = findViewById(R.id.btn_grocery_list);
        Button btnPantry = findViewById(R.id.btn_pantry);
        Button btnMealPlanner = findViewById(R.id.btn_meal_planner);
        Button btnOffers = findViewById(R.id.btn_offers);
        Button btnExport = findViewById(R.id.btn_export);
        LinearLayout linearLayout = findViewById(R.id.LOW_STOCK_PANEL);
        linearLayout.setOnClickListener(v -> {
            Intent intent = new Intent(this, PantryActivity.class);
            intent.putExtra("filter", "lowStock");
            startActivity(intent);
        });
        btnGroceryList.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, GroceryListActivity.class);
            startActivity(intent);
        });

        btnPantry.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, PantryActivity.class);
            startActivity(intent);
        });

        btnMealPlanner.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MealPlannerActivity.class);
            startActivity(intent);
        });

        btnOffers.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, OffersActivity.class);
            startActivity(intent);
        });

        btnExport.setOnClickListener(v -> exportData());
    }

    private void updateDashboardStats() {
        int totalGroceryItems = databaseHelper.getTotalGroceryItems();
        int totalPantryItems = databaseHelper.getTotalPantryItems();
        int lowStockCount = databaseHelper.getLowStockCount(MainActivity.threshold); // Threshold of 3

        tvTotalItems.setText(String.valueOf(totalGroceryItems + totalPantryItems));
        tvLowStock.setText(String.valueOf(lowStockCount));
        tvExpiringSoon.setText("0"); // Placeholder - could be enhanced with actual expiry checking
    }

    private void exportData() {
        // TODO: Implement CSV export functionality
        Toast.makeText(this, "Export functionality coming soon!", Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        
        if (id == R.id.action_settings) {
            Intent i = new Intent(this, SettingsPage.class);
            startActivity(i);
            return true;
        } else if (id == R.id.action_help) {
            Toast.makeText(this, "Help", Toast.LENGTH_SHORT).show();
            return true;
        }
        
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateDashboardStats();
    }



}