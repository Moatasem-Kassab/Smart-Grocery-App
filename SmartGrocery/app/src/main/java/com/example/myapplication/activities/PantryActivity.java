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
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.MainActivity;
import com.example.myapplication.R;
import com.example.myapplication.adapters.PantryAdapter;
import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.models.Category;
import com.example.myapplication.models.PantryItem;

import java.util.ArrayList;
import java.util.List;

public class PantryActivity extends AppCompatActivity {
    private DatabaseHelper databaseHelper;
    private RecyclerView recyclerView;
    private PantryAdapter adapter;
    private List<PantryItem> pantryItems;
    private List<Category> categories;
    private RadioGroup radioGroupFilter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantry);

        // Initialize database
        databaseHelper = new DatabaseHelper(this);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Pantry Stock");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Initialize views
        recyclerView = findViewById(R.id.recycler_view_pantry);
        Button btnAddItem = findViewById(R.id.btn_add_item);
        radioGroupFilter = findViewById(R.id.radio_group_filter);

        // Setup RecyclerView
        pantryItems = new ArrayList<>();
        adapter = new PantryAdapter(pantryItems, this::onItemClick, this::onItemLongClick);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Load categories
        categories = databaseHelper.getAllCategories();

        // Setup click listeners
        btnAddItem.setOnClickListener(v -> showAddItemDialog());

        // Setup filter radio group
        radioGroupFilter.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.radio_all) {
                loadAllPantryItems();
            } else if (checkedId == R.id.radio_low_stock) {
                loadLowStockItems();
            } else if (checkedId == R.id.radio_expiring) {
                loadExpiringItems();
            }
        });

        String filter = getIntent().getStringExtra("filter");
        if((filter != null) && (filter.equals("lowStock"))){
            radioGroupFilter.clearCheck();
            radioGroupFilter.check(R.id.radio_low_stock);
            loadLowStockItems();
        }else{
            loadAllPantryItems();
        }
    }

    private void loadAllPantryItems() {
        pantryItems.clear();
        pantryItems.addAll(databaseHelper.getAllPantryItems());
        adapter.notifyDataSetChanged();
    }

    private void loadLowStockItems() {
        pantryItems.clear();
        pantryItems.addAll(databaseHelper.getLowStockItems(MainActivity.threshold)); // Threshold of 3
        adapter.notifyDataSetChanged();
    }

    private void loadExpiringItems() {
        // TODO: Implement expiring items filter
        Toast.makeText(this, "Expiring items filter coming soon!", Toast.LENGTH_SHORT).show();
        loadAllPantryItems();
    }

    private void showAddItemDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_add_pantry_item, null);

        EditText etName = dialogView.findViewById(R.id.et_item_name);
        EditText etQuantity = dialogView.findViewById(R.id.et_quantity);
        EditText etExpiryDate = dialogView.findViewById(R.id.et_expiry_date);
        Spinner spinnerCategory = dialogView.findViewById(R.id.spinner_category);

        // Setup category spinner
        List<String> categoryNames = new ArrayList<>();
        for (Category category : categories) {
            categoryNames.add(category.getName());
        }
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categoryNames);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);

        builder.setView(dialogView)
                .setTitle("Add Pantry Item")
                .setPositiveButton("Add", (dialog, which) -> {
                    String name = etName.getText().toString().trim();
                    String quantityStr = etQuantity.getText().toString().trim();
                    String expiryDate = etExpiryDate.getText().toString().trim();
                    String category = spinnerCategory.getSelectedItem().toString();

                    if (name.isEmpty()) {
                        Toast.makeText(this, "Please enter item name", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    int quantity = 0;
                    if (!quantityStr.isEmpty()) {
                        try {
                            quantity = Integer.parseInt(quantityStr);
                        } catch (NumberFormatException e) {
                            quantity = 0;
                        }
                    }

                    PantryItem item = new PantryItem(name, category, quantity, expiryDate);

                    long result = databaseHelper.addPantryItem(item);
                    if (result != -1) {
                        Toast.makeText(this, "Item added successfully", Toast.LENGTH_SHORT).show();
                        loadAllPantryItems();
                    } else {
                        Toast.makeText(this, "Failed to add item", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null);

        builder.create().show();
    }

    private void onItemClick(PantryItem item) {
        showEditItemDialog(item);
    }

    private void onItemLongClick(PantryItem item) {
        showDeleteConfirmDialog(item);
    }

    private void showEditItemDialog(PantryItem item) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_add_pantry_item, null);

        EditText etName = dialogView.findViewById(R.id.et_item_name);
        EditText etQuantity = dialogView.findViewById(R.id.et_quantity);
        EditText etExpiryDate = dialogView.findViewById(R.id.et_expiry_date);
        Spinner spinnerCategory = dialogView.findViewById(R.id.spinner_category);

        // Pre-fill fields
        etName.setText(item.getName());
        etQuantity.setText(String.valueOf(item.getQuantity()));
        etExpiryDate.setText(item.getExpiryDate());

        // Setup category spinner
        List<String> categoryNames = new ArrayList<>();
        for (Category category : categories) {
            categoryNames.add(category.getName());
        }
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categoryNames);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);

        // Set selected category
        int categoryIndex = categoryNames.indexOf(item.getCategory());
        if (categoryIndex >= 0) {
            spinnerCategory.setSelection(categoryIndex);
        }

        builder.setView(dialogView)
                .setTitle("Edit Pantry Item")
                .setPositiveButton("Update", (dialog, which) -> {
                    String name = etName.getText().toString().trim();
                    String quantityStr = etQuantity.getText().toString().trim();
                    String expiryDate = etExpiryDate.getText().toString().trim();
                    String category = spinnerCategory.getSelectedItem().toString();

                    if (name.isEmpty()) {
                        Toast.makeText(this, "Please enter item name", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    int quantity = 0;
                    if (!quantityStr.isEmpty()) {
                        try {
                            quantity = Integer.parseInt(quantityStr);
                        } catch (NumberFormatException e) {
                            quantity = 0;
                        }
                    }

                    item.setName(name);
                    item.setCategory(category);
                    item.setQuantity(quantity);
                    item.setExpiryDate(expiryDate);

                    int result = databaseHelper.updatePantryItem(item);
                    if (result > 0) {
                        Toast.makeText(this, "Item updated successfully", Toast.LENGTH_SHORT).show();
                        loadAllPantryItems();
                    } else {
                        Toast.makeText(this, "Failed to update item", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null);

        builder.create().show();
    }

    private void showDeleteConfirmDialog(PantryItem item) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Item")
                .setMessage("Are you sure you want to delete '" + item.getName() + "'?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    databaseHelper.deletePantryItem(item.getId());
                    Toast.makeText(this, "Item deleted successfully", Toast.LENGTH_SHORT).show();
                    loadAllPantryItems();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.pantry_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        
        if (id == android.R.id.home) {
            onBackPressed();
            return true;
        } else if (id == R.id.action_export_csv) {
            exportToCSV();
            return true;
        }
        
        return super.onOptionsItemSelected(item);
    }

    private void exportToCSV() {
        // TODO: Implement CSV export functionality
        Toast.makeText(this, "CSV export coming soon!", Toast.LENGTH_SHORT).show();
    }


}
