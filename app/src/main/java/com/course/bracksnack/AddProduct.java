package com.course.bracksnack;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class AddProduct extends AppCompatActivity {

    private Uri imageUri;
    private EditText productNameEditText;
    private EditText productDescriptionEditText;
    private EditText productPriceEditText;
    private EditText productRatingEditText;
    private ImageView productImageView;
    private Button selectImageButton;
    private Button submitProductButton;
    private DBHelper databaseHelper;
    private ActivityResultLauncher<Intent> pickImageLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_product);

        productNameEditText = findViewById(R.id.productName);
        productDescriptionEditText = findViewById(R.id.productDescription);
        productPriceEditText = findViewById(R.id.productPrice);
        productRatingEditText = findViewById(R.id.productRating);
        productImageView = findViewById(R.id.productImageView);
        selectImageButton = findViewById(R.id.selectImageButton);
        submitProductButton = findViewById(R.id.submitProductButton);
        databaseHelper = new DBHelper(this);

        pickImageLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
            @Override
            public void onActivityResult(ActivityResult result) {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Intent data = result.getData();
                    if (data != null && data.getData() != null) {
                        imageUri = data.getData();
                        productImageView.setImageURI(imageUri);
                    }
                }
            }
        });

        selectImageButton.setOnClickListener(v -> openImagePicker());

        // Set up product submission
        submitProductButton.setOnClickListener(v -> insertProduct());
    }

    private void openImagePicker() {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        pickImageLauncher.launch(intent);
    }

    private void insertProduct() {
        String name = productNameEditText.getText().toString().trim();
        String description = productDescriptionEditText.getText().toString().trim();
        String priceString = productPriceEditText.getText().toString().trim();
        String ratingString = productRatingEditText.getText().toString().trim();

        if (name.isEmpty() || description.isEmpty() || priceString.isEmpty() || ratingString.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double price;
        double rating;
        try {
            price = Double.parseDouble(priceString);
            rating = Double.parseDouble(ratingString);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid price or rating format", Toast.LENGTH_SHORT).show();
            return;
        }

        byte[] imageBytes = null;
        if (imageUri != null) {
            try {
                InputStream inputStream = getContentResolver().openInputStream(imageUri);
                imageBytes = getBytesFromInputStream(inputStream);
            } catch (Exception e) {
                Toast.makeText(this, "Failed to process image", Toast.LENGTH_SHORT).show();
                e.printStackTrace();
                return;
            }
        }

        boolean result = databaseHelper.insertProduct(name, description, price, rating, imageBytes);
        if (result) {
            Intent intent = new Intent(AddProduct.this, AdminManage.class);
            startActivity(intent);
            Toast.makeText(this, "Product added successfully", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Failed to add product", Toast.LENGTH_SHORT).show();
        }
    }

    private byte[] getBytesFromInputStream(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int bytesRead;

        while ((bytesRead = inputStream.read(buffer)) != -1) {
            byteArrayOutputStream.write(buffer, 0, bytesRead);
        }

        return byteArrayOutputStream.toByteArray();
    }



}
