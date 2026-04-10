# Smart Grocery Manager

A comprehensive Android application for managing grocery shopping, pantry inventory, meal planning, and tracking offers/discounts.

## Features

### 🏠 Dashboard
- **Summary Statistics**: Total items, low stock alerts, expiring items
- **Quick Navigation**: Easy access to all app sections
- **Real-time Updates**: Live data from SQLite database

### 🛒 Grocery List Management
- **Add/Edit/Delete**: Full CRUD operations for shopping items
- **Category Organization**: Organized by food categories
- **Quantity Tracking**: Set quantities and add notes
- **Purchase Status**: Mark items as purchased with visual indicators
- **Smart Sorting**: Unpurchased items appear first

### 🏠 Pantry Stock Management
- **Inventory Tracking**: Monitor item quantities and expiry dates
- **Smart Filtering**: View all items, low stock, or expiring items
- **Color Coding**: Visual indicators for stock levels (Green/Yellow/Red)
- **Category Organization**: Group items by food categories

### 🍽️ Meal Planner
- **Weekly Planning**: Plan meals for each day of the week
- **Ingredient Linking**: Connect meals to pantry items
- **Grocery List Generation**: Automatically add missing ingredients to shopping list

### 💰 Offers & Discounts
- **Store Offers**: Track supermarket deals and promotions
- **Discount Details**: Store, discount description, and validity period
- **Smart Filtering**: Filter offers by store or category

### 📊 Data Management
- **SQLite Database**: Full CRUD operations with persistent storage
- **CSV Export**: Export data for backup and analysis
- **Search & Filter**: Find items quickly with advanced filtering

## Technical Implementation

### UI Components Used
- **Button**: Navigation, Add Item, Place Order
- **EditText**: Add/Edit item names, quantities, notes
- **Label**: Section headings, stat values
- **RecyclerView**: Grocery list, Pantry items, Meal plans, Offers
- **Spinner**: Select category, ingredient type
- **RadioGroup/RadioButton**: Filter Pantry (All/Low/Expiring)
- **Intent**: Navigate between activities
- **Toast**: Confirmations and alerts
- **OptionsMenu/Submenu**: Settings, Filter Offers
- **Context Menu**: Long-press actions for items
- **Popup Menu**: Quick actions on list items

### Database Structure
The app uses SQLite with the following tables:
- `grocery_list`: Shopping items with purchase status
- `pantry_stock`: Inventory items with quantities and expiry dates
- `meal_planner`: Weekly meal planning
- `meal_ingredients`: Ingredients required for each meal
- `offers`: Store offers and discounts
- `categories`: Food categories for organization

### Architecture
- **Model-View-Controller**: Clean separation of concerns
- **Adapter Pattern**: RecyclerView adapters for list management
- **Database Helper**: Centralized SQLite operations
- **Activity-based Navigation**: Intents for screen transitions

## Screenshots

The app features a modern, Material Design interface with:
- Clean dashboard with statistics cards
- Organized lists with category badges
- Intuitive add/edit dialogs
- Responsive layouts for all screen sizes

## Installation & Setup

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK API 24+ (Android 7.0)
- Java 8 or later

### Build Instructions

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd MyApplication6
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Open the project folder
   - Wait for Gradle sync to complete

3. **Build the project**
   - Click `Build > Make Project` or press `Ctrl+F9`
   - Resolve any dependency issues if they arise

4. **Run on device/emulator**
   - Connect Android device or start emulator
   - Click `Run > Run 'app'` or press `Shift+F10`

### Dependencies
The app uses the following key dependencies:
- `androidx.recyclerview:recyclerview:1.3.2`
- `androidx.room:room-runtime:2.6.1`
- `androidx.lifecycle:lifecycle-viewmodel:2.7.0`
- `androidx.navigation:navigation-fragment:2.7.6`
- `org.apache.commons:commons-csv:1.10.0`

## Usage Guide

### Getting Started
1. **Launch the app** - You'll see the dashboard with summary statistics
2. **Add Grocery Items** - Tap "Grocery List" and use the + button
3. **Manage Pantry** - Track your current inventory and expiry dates
4. **Plan Meals** - Create weekly meal plans
5. **Track Offers** - Monitor store deals and discounts

### Key Features
- **Long-press items** for quick actions (edit/delete)
- **Tap items** to edit details
- **Use filters** to view specific categories or conditions
- **Export data** for backup and analysis

## Project Structure

```
app/src/main/
├── java/com/example/myapplication/
│   ├── activities/           # All activity classes
│   ├── adapters/            # RecyclerView adapters
│   ├── database/            # Database helper and models
│   ├── models/              # Data model classes
│   └── MainActivity.java    # Main dashboard
├── res/
│   ├── drawable/            # Custom drawables and shapes
│   ├── layout/              # Activity and item layouts
│   ├── menu/                # Menu resources
│   └── values/              # Colors, themes, strings
└── AndroidManifest.xml      # App configuration
```

## Future Enhancements

- **Notifications**: Expiry alerts and low stock reminders
- **Barcode Scanning**: Quick item addition
- **Cloud Sync**: Backup and multi-device support
- **Recipe Integration**: Link meals to recipe databases
- **Shopping History**: Track spending and buying patterns
- **Nutritional Information**: Health and dietary tracking

## Contributing

This project demonstrates Android development best practices including:
- Modern UI/UX design principles
- Efficient database operations
- Clean code architecture
- Comprehensive error handling
- User-friendly interfaces

## License

This project is created for educational and demonstration purposes.

## Support

For questions or issues, please refer to the project documentation or create an issue in the repository.

---

**Smart Grocery Manager** - Making grocery shopping smarter and more organized! 🛒🏠🍽️
