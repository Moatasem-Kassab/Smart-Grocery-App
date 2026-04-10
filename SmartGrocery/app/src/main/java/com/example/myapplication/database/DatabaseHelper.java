package com.example.myapplication.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.myapplication.models.Category;
import com.example.myapplication.models.GroceryItem;
import com.example.myapplication.models.Meal;
import com.example.myapplication.models.Offer;
import com.example.myapplication.models.PantryItem;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "GroceryManager.db";
    private static final int DATABASE_VERSION = 1;

    // Table names
    public static final String TABLE_CATEGORIES = "categories";
    public static final String TABLE_GROCERY_LIST = "grocery_list";
    public static final String TABLE_PANTRY_STOCK = "pantry_stock";
    public static final String TABLE_MEAL_PLANNER = "meal_planner";
    public static final String TABLE_MEAL_INGREDIENTS = "meal_ingredients";
    public static final String TABLE_OFFERS = "offers";

    // Common columns
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NAME = "name";

    // Categories table
    public static final String COLUMN_CATEGORY_NAME = "name";

    // Grocery list table
    public static final String COLUMN_GROCERY_CATEGORY = "category";
    public static final String COLUMN_GROCERY_QUANTITY = "quantity";
    public static final String COLUMN_GROCERY_PURCHASED = "purchased";
    public static final String COLUMN_GROCERY_NOTES = "notes";

    // Pantry stock table
    public static final String COLUMN_PANTRY_CATEGORY = "category";
    public static final String COLUMN_PANTRY_QUANTITY = "quantity";
    public static final String COLUMN_PANTRY_EXPIRY_DATE = "expiry_date";

    // Meal planner table
    public static final String COLUMN_MEAL_NAME = "meal_name";
    public static final String COLUMN_DAY_OF_WEEK = "day_of_week";

    // Meal ingredients table
    public static final String COLUMN_MEAL_ID = "meal_id";
    public static final String COLUMN_PANTRY_ITEM_ID = "pantry_item_id";
    public static final String COLUMN_QUANTITY_REQUIRED = "quantity_required";

    // Offers table
    public static final String COLUMN_OFFER_ITEM_NAME = "item_name";
    public static final String COLUMN_STORE_NAME = "store_name";
    public static final String COLUMN_DISCOUNT = "discount";
    public static final String COLUMN_VALID_UNTIL = "valid_until";

    // Create table statements
    private static final String CREATE_TABLE_CATEGORIES = "CREATE TABLE " + TABLE_CATEGORIES + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_CATEGORY_NAME + " TEXT NOT NULL)";

    private static final String CREATE_TABLE_GROCERY_LIST = "CREATE TABLE " + TABLE_GROCERY_LIST + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_NAME + " TEXT NOT NULL, "
            + COLUMN_GROCERY_CATEGORY + " TEXT, "
            + COLUMN_GROCERY_QUANTITY + " INTEGER DEFAULT 1, "
            + COLUMN_GROCERY_PURCHASED + " INTEGER DEFAULT 0, "
            + COLUMN_GROCERY_NOTES + " TEXT)";

    private static final String CREATE_TABLE_PANTRY_STOCK = "CREATE TABLE " + TABLE_PANTRY_STOCK + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_NAME + " TEXT NOT NULL, "
            + COLUMN_PANTRY_CATEGORY + " TEXT, "
            + COLUMN_PANTRY_QUANTITY + " INTEGER DEFAULT 0, "
            + COLUMN_PANTRY_EXPIRY_DATE + " TEXT)";

    private static final String CREATE_TABLE_MEAL_PLANNER = "CREATE TABLE " + TABLE_MEAL_PLANNER + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_MEAL_NAME + " TEXT NOT NULL, "
            + COLUMN_DAY_OF_WEEK + " TEXT NOT NULL)";

    private static final String CREATE_TABLE_MEAL_INGREDIENTS = "CREATE TABLE " + TABLE_MEAL_INGREDIENTS + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_MEAL_ID + " INTEGER, "
            + COLUMN_PANTRY_ITEM_ID + " INTEGER, "
            + COLUMN_QUANTITY_REQUIRED + " INTEGER DEFAULT 1)";

    private static final String CREATE_TABLE_OFFERS = "CREATE TABLE " + TABLE_OFFERS + "("
            + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_OFFER_ITEM_NAME + " TEXT NOT NULL, "
            + COLUMN_STORE_NAME + " TEXT NOT NULL, "
            + COLUMN_DISCOUNT + " TEXT NOT NULL, "
            + COLUMN_VALID_UNTIL + " TEXT NOT NULL)";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_CATEGORIES);
        db.execSQL(CREATE_TABLE_GROCERY_LIST);
        db.execSQL(CREATE_TABLE_PANTRY_STOCK);
        db.execSQL(CREATE_TABLE_MEAL_PLANNER);
        db.execSQL(CREATE_TABLE_MEAL_INGREDIENTS);
        db.execSQL(CREATE_TABLE_OFFERS);
        
        // Insert default categories
        insertDefaultCategories(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_OFFERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MEAL_INGREDIENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MEAL_PLANNER);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PANTRY_STOCK);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_GROCERY_LIST);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CATEGORIES);
        onCreate(db);
    }

    private void insertDefaultCategories(SQLiteDatabase db) {
        String[] categories = {"Fruits", "Vegetables", "Dairy", "Meat", "Grains", "Beverages", "Snacks", "Household"};
        for (String category : categories) {
            ContentValues values = new ContentValues();
            values.put(COLUMN_CATEGORY_NAME, category);
            db.insert(TABLE_CATEGORIES, null, values);
        }
    }

    // CRUD operations for Grocery Items
    public long addGroceryItem(GroceryItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, item.getName());
        values.put(COLUMN_GROCERY_CATEGORY, item.getCategory());
        values.put(COLUMN_GROCERY_QUANTITY, item.getQuantity());
        values.put(COLUMN_GROCERY_PURCHASED, item.isPurchased() ? 1 : 0);
        values.put(COLUMN_GROCERY_NOTES, item.getNotes());
        return db.insert(TABLE_GROCERY_LIST, null, values);
    }

    public List<GroceryItem> getAllGroceryItems() {
        List<GroceryItem> items = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_GROCERY_LIST + " ORDER BY " + COLUMN_GROCERY_PURCHASED + ", " + COLUMN_NAME;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                GroceryItem item = new GroceryItem();
                item.setId(cursor.getInt(cursor.getColumnIndex(COLUMN_ID)));
                item.setName(cursor.getString(cursor.getColumnIndex(COLUMN_NAME)));
                item.setCategory(cursor.getString(cursor.getColumnIndex(COLUMN_GROCERY_CATEGORY)));
                item.setQuantity(cursor.getInt(cursor.getColumnIndex(COLUMN_GROCERY_QUANTITY)));
                item.setPurchased(cursor.getInt(cursor.getColumnIndex(COLUMN_GROCERY_PURCHASED)) == 1);
                item.setNotes(cursor.getString(cursor.getColumnIndex(COLUMN_GROCERY_NOTES)));
                items.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return items;
    }

    public int updateGroceryItem(GroceryItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, item.getName());
        values.put(COLUMN_GROCERY_CATEGORY, item.getCategory());
        values.put(COLUMN_GROCERY_QUANTITY, item.getQuantity());
        values.put(COLUMN_GROCERY_PURCHASED, item.isPurchased() ? 1 : 0);
        values.put(COLUMN_GROCERY_NOTES, item.getNotes());
        return db.update(TABLE_GROCERY_LIST, values, COLUMN_ID + " = ?", new String[]{String.valueOf(item.getId())});
    }

    public void deleteGroceryItem(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_GROCERY_LIST, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }

    // CRUD operations for Pantry Items
    public long addPantryItem(PantryItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, item.getName());
        values.put(COLUMN_PANTRY_CATEGORY, item.getCategory());
        values.put(COLUMN_PANTRY_QUANTITY, item.getQuantity());
        values.put(COLUMN_PANTRY_EXPIRY_DATE, item.getExpiryDate());
        return db.insert(TABLE_PANTRY_STOCK, null, values);
    }

    public List<PantryItem> getAllPantryItems() {
        List<PantryItem> items = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_PANTRY_STOCK + " ORDER BY " + COLUMN_NAME;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                PantryItem item = new PantryItem();
                item.setId(cursor.getInt(cursor.getColumnIndex(COLUMN_ID)));
                item.setName(cursor.getString(cursor.getColumnIndex(COLUMN_NAME)));
                item.setCategory(cursor.getString(cursor.getColumnIndex(COLUMN_PANTRY_CATEGORY)));
                item.setQuantity(cursor.getInt(cursor.getColumnIndex(COLUMN_PANTRY_QUANTITY)));
                item.setExpiryDate(cursor.getString(cursor.getColumnIndex(COLUMN_PANTRY_EXPIRY_DATE)));
                items.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return items;
    }

    public int updatePantryItem(PantryItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAME, item.getName());
        values.put(COLUMN_PANTRY_CATEGORY, item.getCategory());
        values.put(COLUMN_PANTRY_QUANTITY, item.getQuantity());
        values.put(COLUMN_PANTRY_EXPIRY_DATE, item.getExpiryDate());
        return db.update(TABLE_PANTRY_STOCK, values, COLUMN_ID + " = ?", new String[]{String.valueOf(item.getId())});
    }

    public void deletePantryItem(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_PANTRY_STOCK, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }

    public List<PantryItem> getLowStockItems(int threshold) {
        List<PantryItem> items = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_PANTRY_STOCK + " WHERE " + COLUMN_PANTRY_QUANTITY + " <= ?";
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(threshold)});

        if (cursor.moveToFirst()) {
            do {
                PantryItem item = new PantryItem();
                item.setId(cursor.getInt(cursor.getColumnIndex(COLUMN_ID)));
                item.setName(cursor.getString(cursor.getColumnIndex(COLUMN_NAME)));
                item.setCategory(cursor.getString(cursor.getColumnIndex(COLUMN_PANTRY_CATEGORY)));
                item.setQuantity(cursor.getInt(cursor.getColumnIndex(COLUMN_PANTRY_QUANTITY)));
                item.setExpiryDate(cursor.getString(cursor.getColumnIndex(COLUMN_PANTRY_EXPIRY_DATE)));
                items.add(item);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return items;
    }

    // Get all categories
    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_CATEGORIES + " ORDER BY " + COLUMN_CATEGORY_NAME;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Category category = new Category();
                category.setId(cursor.getInt(cursor.getColumnIndex(COLUMN_ID)));
                category.setName(cursor.getString(cursor.getColumnIndex(COLUMN_CATEGORY_NAME)));
                categories.add(category);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return categories;
    }

    // Get dashboard statistics
    public int getTotalGroceryItems() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_GROCERY_LIST, null);
        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        return count;
    }

    public int getTotalPantryItems() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_PANTRY_STOCK, null);
        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        return count;
    }

    public int getLowStockCount(int threshold) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_PANTRY_STOCK + " WHERE " + COLUMN_PANTRY_QUANTITY + " <= ?", new String[]{String.valueOf(threshold)});
        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        return count;
    }
}
