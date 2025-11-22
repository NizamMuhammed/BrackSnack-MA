package com.course.bracksnack;
import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AdminManage extends AppCompatActivity {

    Button manProductbtn;
    Button manCustomers;
    Button manOrders;
    Button logoutButton; // Declare the logout button

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_manage);

        // Initialize buttons
        manProductbtn = findViewById(R.id.manageProductButton);
        manCustomers = findViewById(R.id.ManageCustomerButton); // Assuming there's a button for managing customers
        manOrders = findViewById(R.id.checkOrders);
        logoutButton = findViewById(R.id.btnLogout);

        // Handle window insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        manOrders.setOnClickListener(v -> {
            Intent intent = new Intent(AdminManage.this, OrdersActivity.class);
            startActivity(intent);
            Toast.makeText(AdminManage.this, "Orders page", Toast.LENGTH_SHORT).show();
        });

        // Set click listener for manage product button
        manProductbtn.setOnClickListener(v -> {
            Intent intent = new Intent(AdminManage.this, AddProduct.class);
            startActivity(intent);
            Toast.makeText(AdminManage.this, "Going to add product", Toast.LENGTH_SHORT).show();
        });

        // Example click listener for manage customers button
        manCustomers.setOnClickListener(v -> {
            Intent intent = new Intent(AdminManage.this, RegisterActivity.class);
            startActivity(intent);
            Toast.makeText(AdminManage.this, "Add customers", Toast.LENGTH_SHORT).show();
        });
        logoutButton.setOnClickListener(v -> {
            showLogoutConfirmationDialog();
        });
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        // Disable the back button
        Toast.makeText(this, "Logout to go back", Toast.LENGTH_SHORT).show();
        // No call to super.onBackPressed(), so the activity won't navigate back
    }

    private void showLogoutConfirmationDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        // Implement your logout logic here
                        Toast.makeText(AdminManage.this, "Logged out", Toast.LENGTH_SHORT).show();

                        // Redirect to login activity
                        Intent intent = new Intent(AdminManage.this, LoginActivity.class);
                        startActivity(intent);
                        finish(); // Finish the current activity
                    }
                })
                .setNegativeButton("No", null)
                .show();
    }

}
