// OrdersAdapter.java
package com.course.bracksnack;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class OrdersAdapter extends RecyclerView.Adapter<OrdersAdapter.ViewHolder> {

    private Context context;
    private List<Order> orders;

    public OrdersAdapter(Context context, List<Order> orders) {
        this.context = context;
        this.orders = orders;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_order, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Order order = orders.get(position);
        holder.orderId.setText("Order ID: " + order.getId());
        holder.orderTotalPrice.setText("Total Price: Rs." + order.getTotalPrice());
    }

    @Override
    public int getItemCount() {
        return orders.size();
    }

    public List<Order> getOrders() {
        return orders;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView orderId;
        TextView orderTotalPrice;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            orderId = itemView.findViewById(R.id.orderId);
            orderTotalPrice = itemView.findViewById(R.id.orderTotalPrice);
        }
    }
}
