package com.course.bracksnack;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private List<Product> products;
    private Context context;
    private DBHelper dbHelper; // Add this for database operations

    public ProductAdapter(Context context, List<Product> products) {
        this.context = context;
        this.products = products;
        this.dbHelper = new DBHelper(context); // Initialize DBHelper
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product product = products.get(position);
        holder.productName.setText(product.getName());
        holder.productDescription.setText(product.getDescription());
        holder.productRating.setText(String.format("Rating: %.2f /10.00", product.getRating()));
        holder.productPrice.setText(String.format("Rs.%.2f", product.getPrice()));

        if (product.getImageUrl() != null) {
            byte[] imageBytes = product.getImageUrl();
            if (imageBytes != null) {
                Bitmap bitmap = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                holder.productImage.setImageBitmap(bitmap);
            } else {
                holder.productImage.setImageResource(R.drawable.plus); // Default image
            }
        } else {
            holder.productImage.setImageResource(R.drawable.plus); // Default image
        }

        // Set the onClickListener for the Add to Cart button
        holder.addToCartBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int userId = getCurrentUserId(); // Implement this method to get the current user's ID
                if (dbHelper.addToCart(product.getId(), userId)) {
                    // Notify the user that the item has been added to the cart
                    Toast.makeText(context, "Added to cart!", Toast.LENGTH_SHORT).show();
                } else {
                    // Notify the user that there was an error adding the item to the cart
                    Toast.makeText(context, "Failed to add to cart.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private int getCurrentUserId() {
        // Implement this method to return the ID of the currently logged-in user
        // This is just a placeholder; replace with actual implementation
        return 1;
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView productImage;
        TextView productName;
        TextView productDescription;
        TextView productPrice;
        TextView productRating;
        Button addToCartBtn; // Add this button to the ViewHolder

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            productImage = itemView.findViewById(R.id.product_image);
            productName = itemView.findViewById(R.id.product_name);
            productDescription = itemView.findViewById(R.id.product_description);
            productPrice = itemView.findViewById(R.id.product_price);
            productRating = itemView.findViewById(R.id.product_rating);
            addToCartBtn = itemView.findViewById(R.id.addToCartBtn); // Initialize the Add to Cart button
        }
    }
}
