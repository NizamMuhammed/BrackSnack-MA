// OrdersActivity.java
package com.course.bracksnack;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class OrdersActivity extends AppCompatActivity {

    private RecyclerView recyclerViewOrders;
    private OrdersAdapter ordersAdapter;
    private DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);

        recyclerViewOrders = findViewById(R.id.recyclerViewOrders);
        Button confirmOrdersButton = findViewById(R.id.confirmOrdersButton);
        dbHelper = new DBHelper(this);

        recyclerViewOrders.setLayoutManager(new LinearLayoutManager(this));
        loadOrders();

        confirmOrdersButton.setOnClickListener(v -> {
            confirmOrders();
        });
    }

    private void loadOrders() {
        List<Order> orders = dbHelper.getOrders();
        ordersAdapter = new OrdersAdapter(this, orders);
        recyclerViewOrders.setAdapter(ordersAdapter);
    }

    private void confirmOrders() {
        List<Order> orders = ordersAdapter.getOrders();
        for (Order order : orders) {
            boolean isUpdated = dbHelper.updateOrderStatus(order.getId(), "confirmed");
            if (isUpdated) {
                Toast.makeText(this, "Order " + order.getId() + " confirmed.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Failed to confirm order " + order.getId(), Toast.LENGTH_SHORT).show();
            }
        }
        loadOrders(); // Reload the orders to update the UI
    }
}
