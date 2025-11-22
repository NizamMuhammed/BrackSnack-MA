package com.course.bracksnack;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.media3.common.util.Log;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CartActivity extends AppCompatActivity {

    private RecyclerView recyclerViewCart;
    private CartAdapter cartAdapter;
    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        recyclerViewCart = findViewById(R.id.recyclerViewCart);
        Button checkoutButton = findViewById(R.id.checkoutButton);
        dbHelper = new DBHelper(this);

        recyclerViewCart.setLayoutManager(new LinearLayoutManager(this));
        loadCartItems();

        checkoutButton.setOnClickListener(v -> {
            double totalPrice = cartAdapter.getTotalPrice();
            processCheckout(totalPrice);
        });
    }

    private void loadCartItems() {
        int userId = getCurrentUserId(); // Implement this method to get the current user's ID
        List<CartItem> cartItems = dbHelper.getCartItems(userId);

        cartAdapter = new CartAdapter(this, cartItems);
        recyclerViewCart.setAdapter(cartAdapter);
    }

    private int getCurrentUserId() {
        // Implement this method to return the ID of the currently logged-in user
        return 1; // Placeholder
    }

    @SuppressLint("UnsafeOptInUsageError")
    private void processCheckout(double totalPrice) {
        int userId = getCurrentUserId(); // Get the current user's ID
        Log.d("CartActivity", "Processing checkout for user: " + userId + " with total price: " + totalPrice);

        // Save the pending order
        boolean isOrderSaved = dbHelper.saveOrder(userId, totalPrice);
        Log.d("CartActivity", "Order saved: " + isOrderSaved);

        if (isOrderSaved) {
            // Clear the cart
            boolean isCartCleared = dbHelper.clearCart(userId);
            if (isCartCleared) {
                // Refresh cart items in the RecyclerView
                loadCartItems(); // Reload items to reflect the cleared cart
                Toast.makeText(this, "Checkout successful! Total Price: Rs." + totalPrice, Toast.LENGTH_LONG).show();
                // Optionally, redirect to another activity (e.g., OrderConfirmationActivity)
            } else {
                Toast.makeText(this, "Failed to clear cart. Please try again.", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Checkout failed. Please try again.", Toast.LENGTH_SHORT).show();
        }
    }

}

