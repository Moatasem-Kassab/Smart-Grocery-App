package com.example.myapplication.models;

public class Offer {
    private int id;
    private String itemName;
    private String storeName;
    private String discount;
    private String validUntil;

    public Offer() {}

    public Offer(String itemName, String storeName, String discount, String validUntil) {
        this.itemName = itemName;
        this.storeName = storeName;
        this.discount = discount;
        this.validUntil = validUntil;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getDiscount() {
        return discount;
    }

    public void setDiscount(String discount) {
        this.discount = discount;
    }

    public String getValidUntil() {
        return validUntil;
    }

    public void setValidUntil(String validUntil) {
        this.validUntil = validUntil;
    }
}
