package com.example.myapplication.activities;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.adapters.OffersAdapter;
import com.example.myapplication.database.DatabaseHelper;
import com.example.myapplication.models.Offer;

import java.util.ArrayList;
import java.util.List;

public class OffersActivity extends AppCompatActivity {
    private DatabaseHelper databaseHelper;
    private RecyclerView recyclerView;
    private OffersAdapter adapter;
    private List<Offer> offers;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_offers);

        // Initialize database
        databaseHelper = new DatabaseHelper(this);

        // Setup toolbar
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Offers & Discounts");
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Initialize views
        recyclerView = findViewById(R.id.recycler_view_offers);
        Button btnAddOffer = findViewById(R.id.btn_add_offer);

        // Setup RecyclerView
        offers = new ArrayList<>();
        adapter = new OffersAdapter(offers, this::onItemClick, this::onItemLongClick);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Setup click listeners
        btnAddOffer.setOnClickListener(v -> showAddOfferDialog());

        // Load data
        loadOffers();
    }

    private void loadOffers() {
        // TODO: Implement loading offers from database
        offers.clear();
        // For now, add some sample offers
        offers.add(new Offer("Apples", "Walmart", "20% off", "2024-12-31"));
        offers.add(new Offer("Milk", "Target", "Buy 1 Get 1", "2024-12-25"));
        offers.add(new Offer("Bread", "Kroger", "50% off", "2024-12-20"));
        adapter.notifyDataSetChanged();
    }

    private void showAddOfferDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_add_offer, null);

        EditText etItemName = dialogView.findViewById(R.id.et_item_name);
        EditText etStoreName = dialogView.findViewById(R.id.et_store_name);
        EditText etDiscount = dialogView.findViewById(R.id.et_discount);
        EditText etValidUntil = dialogView.findViewById(R.id.et_valid_until);

        builder.setView(dialogView)
                .setTitle("Add Offer")
                .setPositiveButton("Add", (dialog, which) -> {
                    String itemName = etItemName.getText().toString().trim();
                    String storeName = etStoreName.getText().toString().trim();
                    String discount = etDiscount.getText().toString().trim();
                    String validUntil = etValidUntil.getText().toString().trim();

                    if (itemName.isEmpty() || storeName.isEmpty() || discount.isEmpty()) {
                        Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    Offer offer = new Offer(itemName, storeName, discount, validUntil);
                    // TODO: Save to database
                    offers.add(offer);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(this, "Offer added successfully", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null);

        builder.create().show();
    }

    private void onItemClick(Offer offer) {
        showEditOfferDialog(offer);
    }

    private void onItemLongClick(Offer offer) {
        showDeleteConfirmDialog(offer);
    }

    private void showEditOfferDialog(Offer offer) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_add_offer, null);

        EditText etItemName = dialogView.findViewById(R.id.et_item_name);
        EditText etStoreName = dialogView.findViewById(R.id.et_store_name);
        EditText etDiscount = dialogView.findViewById(R.id.et_discount);
        EditText etValidUntil = dialogView.findViewById(R.id.et_valid_until);

        // Pre-fill fields
        etItemName.setText(offer.getItemName());
        etStoreName.setText(offer.getStoreName());
        etDiscount.setText(offer.getDiscount());
        etValidUntil.setText(offer.getValidUntil());

        builder.setView(dialogView)
                .setTitle("Edit Offer")
                .setPositiveButton("Update", (dialog, which) -> {
                    String itemName = etItemName.getText().toString().trim();
                    String storeName = etStoreName.getText().toString().trim();
                    String discount = etDiscount.getText().toString().trim();
                    String validUntil = etValidUntil.getText().toString().trim();

                    if (itemName.isEmpty() || storeName.isEmpty() || discount.isEmpty()) {
                        Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    offer.setItemName(itemName);
                    offer.setStoreName(storeName);
                    offer.setDiscount(discount);
                    offer.setValidUntil(validUntil);
                    // TODO: Update database
                    adapter.notifyDataSetChanged();
                    Toast.makeText(this, "Offer updated successfully", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null);

        builder.create().show();
    }

    private void showDeleteConfirmDialog(Offer offer) {
        new AlertDialog.Builder(this)
                .setTitle("Delete Offer")
                .setMessage("Are you sure you want to delete this offer?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    offers.remove(offer);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(this, "Offer deleted successfully", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.offers_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        
        if (id == android.R.id.home) {
            onBackPressed();
            return true;
        } else if (id == R.id.action_filter) {
            showFilterDialog();
            return true;
        }
        
        return super.onOptionsItemSelected(item);
    }

    private void showFilterDialog() {
        // TODO: Implement filter dialog
        Toast.makeText(this, "Filter functionality coming soon!", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadOffers();
    }
}
