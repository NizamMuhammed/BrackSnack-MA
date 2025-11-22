package com.course.bracksnack;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ProductListActivity extends AppCompatActivity {

    private DBHelper dbHelper;
    private RecyclerView recyclerView;
    private ProductAdapter productAdapter;
    private ImageView cartBtn;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_list);

        cartBtn=findViewById(R.id.cart);
        btnLogout=findViewById(R.id.logoutCus);
        cartBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProductListActivity.this, CartActivity.class); // Replace with your admin activity class
                startActivity(intent);
                Toast.makeText(ProductListActivity.this, "Going to cart", Toast.LENGTH_SHORT).show();
            }
        });
        dbHelper = new DBHelper(this);
        recyclerView = findViewById(R.id.recycler_view);

        List<Product> productList = dbHelper.getAllProducts();

        if (productList.isEmpty()) {
            Log.d("ProductListActivity", "No products available");
        } else {
            productAdapter = new ProductAdapter(this, productList);
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
            recyclerView.setAdapter(productAdapter);
        }
        btnLogout.setOnClickListener(v -> {
            showLogoutConfirmationDialog();
        });

    }

    private void showLogoutConfirmationDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // Implement your logout logic here
                        Toast.makeText(ProductListActivity.this, "Logged out", Toast.LENGTH_SHORT).show();

                        // Redirect to login activity
                        Intent intent = new Intent(ProductListActivity.this, LoginActivity.class);
                        startActivity(intent);
                        finish(); // Finish the current activity
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        // Disable the back button
        Toast.makeText(this, "Logout to go back", Toast.LENGTH_SHORT).show();
        // No call to super.onBackPressed(), so the activity won't navigate back
}}


