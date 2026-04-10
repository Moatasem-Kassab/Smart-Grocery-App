package com.example.myapplication.models;

public class PantryItem {
    private int id;
    private String name;
    private String category;
    private int quantity;
    private String expiryDate;

    public PantryItem() {}

    public PantryItem(String name, String category, int quantity, String expiryDate) {
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }

    public boolean isLowStock(int threshold) {
        return quantity <= threshold;
    }

    public boolean isExpiringSoon() {
        // Simple check - could be enhanced with actual date comparison
        return expiryDate != null && !expiryDate.isEmpty();
    }
}
