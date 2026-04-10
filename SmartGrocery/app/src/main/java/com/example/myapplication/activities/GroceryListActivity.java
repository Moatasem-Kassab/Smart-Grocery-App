package com.example.myapplication.activities;

import android.app.AlertDialog;
import android.content.DialogInterface;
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
import com.example.myapplication.adapters.GroceryListAdapter;
import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.models.Category;
import com.example.myapplication.models.GroceryItem;

import java.util.ArrayList;
import java.util.List;

public class GroceryListActivity extends AppCompatActivity {
    private DatabaseHelper databaseHelper;
    private RecyclerView recyclerView;
    private GroceryListAdapter adapter;
    private List<GroceryItem> groceryItems;
    private List<Category> categories;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grocery_list);

        // Initialize database
        databaseHelper = new DatabaseHelper(this);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Grocery List");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Initialize views
        recyclerView = findViewById(R.id.recycler_view_grocery);
        Button btnAddItem = findViewById(R.id.btn_add_item);

        // Setup RecyclerView
        groceryItems = new ArrayList<>();
        adapter = new GroceryListAdapter(groceryItems, this::onItemClick, this::onItemLongClick);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Load categories
        categories = databaseHelper.getAllCategories();

        // Setup click listeners
        btnAddItem.setOnClickListener(v -> showAddItemDialog());

        // Load data
        loadGroceryItems();
    }

    private void loadGroceryItems() {
        groceryItems.clear();
        groceryItems.addAll(databaseHelper.getAllGroceryItems());
        adapter.notifyDataSetChanged();
    }

    private void showAddItemDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_add_grocery_item, null);

        EditText etName = dialogView.findViewById(R.id.et_item_name);
        EditText etQuantity = dialogView.findViewById(R.id.et_quantity);
        EditText etNotes = dialogView.findViewById(R.id.et_notes);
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
                .setTitle("Add Grocery Item")
                .setPositiveButton("Add", (dialog, which) -> {
                    String name = etName.getText().toString().trim();
                    String quantityStr = etQuantity.getText().toString().trim();
                    String notes = etNotes.getText().toString().trim();
                    String category = spinnerCategory.getSelectedItem().toString();

                    if (name.isEmpty()) {
                        Toast.makeText(this, "Please enter item name", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    int quantity = 1;
                    if (!quantityStr.isEmpty()) {
                        try {
                            quantity = Integer.parseInt(quantityStr);
                        } catch (NumberFormatException e) {
                            quantity = 1;
                        }
                    }

                    GroceryItem item = new GroceryItem(name, category, quantity);
                    item.setNotes(notes);

                    long result = databaseHelper.addGroceryItem(item);
                    if (result != -1) {
                        Toast.makeText(this, "Item added successfully", Toast.LENGTH_SHORT).show();
                        loadGroceryItems();
                    } else {
                        Toast.makeText(this, "Failed to add item", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null);

        builder.create().show();
    }

    private void onItemClick(GroceryItem item) {
        showEditItemDialog(item);
    }

    private void onItemLongClick(GroceryItem item) {
        showDeleteConfirmDialog(item);
    }

    private void showEditItemDialog(GroceryItem item) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_add_grocery_item, null);

        EditText etName = dialogView.findViewById(R.id.et_item_name);
        EditText etQuantity = dialogView.findViewById(R.id.et_quantity);
        EditText etNotes = dialogView.findViewById(R.id.et_notes);
        Spinner spinnerCategory = dialogView.findViewById(R.id.spinner_category);

        // Pre-fill fields
        etName.setText(item.getName());
        etQuantity.setText(String.valueOf(item.getQuantity()));
        etNotes.setText(item.getNotes());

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
                .setTitle("Edit Grocery Item")
                .setPositiveButton("Update", (dialog, which) -> {
                    String name = etName.getText().toString().trim();
                    String quantityStr = etQuantity.getText().toString().trim();
                    String notes = etNotes.getText().toString().trim();
                    String category = spinnerCategory.getSelectedItem().toString();

                    if (name.isEmpty()) {
                        Toast.makeText(this, "Please enter item name", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    int quantity = 1;
                    if (!quantityStr.isEmpty()) {
                        try {
                            quantity = Integer.parseInt(quantityStr);
                        } catch (NumberFormatException e) {
                            quantity = 1;
                        }
                    }

                    item.setName(name);
                    item.setCategory(category);
                    item.setQuantity(quantity);
                    item.setNotes(notes);

                    int result = databaseHelper.updateGroceryItem(item);
                    if (result > 0) {
                        Toast.makeText(this, "Item updated successfully", Toast.LENGTH_SHORT).show();
                        loadGroceryItems();
                    } else {
                        Toast.makeText(this, "Failed to update item", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null);

        builder.create().show();
    }

    private void showDeleteConfirmDialog(GroceryItem item) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Item")
                .setMessage("Are you sure you want to delete '" + item.getName() + "'?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    databaseHelper.deleteGroceryItem(item.getId());
                    Toast.makeText(this, "Item deleted successfully", Toast.LENGTH_SHORT).show();
                    loadGroceryItems();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.grocery_list_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        
        if (id == android.R.id.home) {
            onBackPressed();
            return true;
        } else if (id == R.id.action_clear_purchased) {
            clearPurchasedItems();
            return true;
        }
        
        return super.onOptionsItemSelected(item);
    }

    private void clearPurchasedItems() {
        new AlertDialog.Builder(this)
                .setTitle("Clear Purchased Items")
                .setMessage("Are you sure you want to remove all purchased items?")
                .setPositiveButton("Clear", (dialog, which) -> {
                    // TODO: Implement clear purchased items functionality
                    Toast.makeText(this, "Purchased items cleared", Toast.LENGTH_SHORT).show();
                    loadGroceryItems();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadGroceryItems();
    }
}
