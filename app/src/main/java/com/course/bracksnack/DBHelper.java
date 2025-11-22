package com.course.bracksnack;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
import android.util.Log;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

public class DBHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "dog_food_app.db";
    public static final String DBName ="register.db";

    public DBHelper(@Nullable Context context) {
        super(context, DBName, null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("create table users(email TEXT primary key, password TEXT, owner TEXT, address TEXT, contact INT, role TEXT DEFAULT 'admin')");
        db.execSQL("CREATE TABLE products (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, description TEXT, price REAL,rating REAL, image_url BLOB)");
        db.execSQL("CREATE TABLE reviews (id INTEGER PRIMARY KEY AUTOINCREMENT, product_id INTEGER, user_id INTEGER, rating INTEGER, comment TEXT, FOREIGN KEY(product_id) REFERENCES products(id), FOREIGN KEY(user_id) REFERENCES users(id))");
        db.execSQL("CREATE TABLE cart (cartid INTEGER PRIMARY KEY AUTOINCREMENT, product_id INTEGER, user_id INTEGER,  FOREIGN KEY(product_id) REFERENCES products(id), FOREIGN KEY(user_id) REFERENCES users(id))");
        db.execSQL("CREATE TABLE orders (id INTEGER PRIMARY KEY AUTOINCREMENT,user_id INTEGER,total_price REAL,status TEXT, FOREIGN KEY(user_id) REFERENCES users(email))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("drop table if exists users");
        db.execSQL("DROP TABLE IF EXISTS products");
        db.execSQL("DROP TABLE IF EXISTS reviews");
        db.execSQL("DROP TABLE IF EXISTS cart");
        db.execSQL("DROP TABLE IF EXISTS orders");
        onCreate(db);
    }

    public boolean updateOrderStatus(int orderId, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("status", status);

        int rowsAffected = db.update("orders", values, "id = ?", new String[]{String.valueOf(orderId)});
        return rowsAffected > 0; // Returns true if update was successful
    }

    public List<Order> getOrders() {
        List<Order> orders = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM orders WHERE status = 'pending'", null);

        int idIndex = cursor.getColumnIndex("id");
        int userIdIndex = cursor.getColumnIndex("user_id");
        int totalPriceIndex = cursor.getColumnIndex("total_price");

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(idIndex);
                int userId = cursor.getInt(userIdIndex);
                double totalPrice = cursor.getDouble(totalPriceIndex);

                Order order = new Order(id, userId, totalPrice);
                orders.add(order);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return orders;
    }

    public boolean addToCart(int productId, int userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("product_id", productId);
        values.put("user_id", userId);
        long result = db.insert("cart", null, values);
        return result != -1;
    }
    public boolean saveOrder(int userId, double totalPrice) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("user_id", userId);
        values.put("total_price", totalPrice);
        values.put("status", "pending"); // Set status to pending

        long result = db.insert("orders", null, values);
        return result != -1;
    }

    // Clear the cart for the user
    public boolean clearCart(int userId) {
        SQLiteDatabase db = this.getWritableDatabase();
        try {
            // Assuming you have a table named "cart" with a column "user_id"
            db.delete("cart", "user_id = ?", new String[]{String.valueOf(userId)});
            return true;
        } catch (Exception e) {
            Log.e("DBHelper", "Error clearing cart: " + e.getMessage());
            return false;
        } finally {
            db.close();
        }
    }
    public List<CartItem> getCartItems(int userId) {
        List<CartItem> cartItems = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT p.id, p.name, p.description, p.price, p.rating, p.image_url " +
                "FROM cart c " +
                "INNER JOIN products p ON c.product_id = p.id " +
                "WHERE c.user_id = ?";
        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(userId)});

        int idIndex = cursor.getColumnIndex("id");
        int nameIndex = cursor.getColumnIndex("name");
        int descriptionIndex = cursor.getColumnIndex("description");
        int priceIndex = cursor.getColumnIndex("price");
        int ratingIndex = cursor.getColumnIndex("rating");
        int imageUrlIndex = cursor.getColumnIndex("image_url");

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(idIndex);
                String name = cursor.getString(nameIndex);
                String description = cursor.getString(descriptionIndex);
                double price = cursor.getDouble(priceIndex);
                double rating = cursor.getDouble(ratingIndex);
                byte[] imageUrl = cursor.getBlob(imageUrlIndex);

                Product product = new Product(id, name, description, price, rating, imageUrl);
                cartItems.add(new CartItem(product)); // Assuming CartItem is a class that contains a Product object
            } while (cursor.moveToNext());
        }
        cursor.close();
        return cartItems;
    }



    public boolean insertData(String email, String password, String ownerName, String address, String contact) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("email", email);
        values.put("password", password);
        values.put("contact", contact);
        values.put("address", address);
        values.put("owner", ownerName);
        long result=db.insert("users",null,values);
        if (result==-1) return false;
        else return true;
    }
    public List<Product> getAllProducts() {
        List<Product> productList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM products", null);

        // Verify column indices
        int idIndex = cursor.getColumnIndex("id");
        int nameIndex = cursor.getColumnIndex("name");
        int descriptionIndex = cursor.getColumnIndex("description");
        int priceIndex = cursor.getColumnIndex("price");
        int ratingIndex = cursor.getColumnIndex("rating");
        int imageUrlIndex = cursor.getColumnIndex("image_url");

        if (idIndex == -1 || nameIndex == -1 || descriptionIndex == -1 || priceIndex == -1 || ratingIndex == -1 || imageUrlIndex == -1) {
            Log.e("DBHelper", "One or more column indices are invalid");
            cursor.close();
            return productList;
        }

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(idIndex);
                String name = cursor.getString(nameIndex);
                String description = cursor.getString(descriptionIndex);
                double price = cursor.getDouble(priceIndex);
                double rating = cursor.getDouble(ratingIndex);
                byte[] imageUrl = cursor.getBlob(imageUrlIndex);

                Product product = new Product(id, name, description, price, rating, imageUrl);
                productList.add(product);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return productList;
    }
    public boolean checkUsername(String email){
        SQLiteDatabase myDB=this.getWritableDatabase();
        Cursor cursor=myDB.rawQuery("select * from users where email =? ",new String[]{email});
        if(cursor.getCount()> 0)
            return true;
        else return false;
    }
    public boolean checkUser(String email,String pwd){
        SQLiteDatabase myDB =this.getWritableDatabase();
        Cursor cursor = myDB.rawQuery("select * from users where email =? and password=? ",new String[]{email, pwd});
        if(cursor.getCount()> 0)
            return true;
        else return false;
    }
    public boolean insertProduct(String name, String description, double price, double rating, byte[] image_url) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("description", description);
        values.put("price", price);
        values.put("rating", rating);
        values.put("image_url", image_url);
        long result=db.insert("products",null,values);
        if (result==-1) return false;
        else return true;
    }


}
