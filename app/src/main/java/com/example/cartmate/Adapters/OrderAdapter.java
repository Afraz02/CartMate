package com.example.cartmate.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cartmate.R;
import com.example.cartmate.models.Order;

import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.ViewHolder> {

    private Context context;
    private List<Order> orderList;

    public OrderAdapter(Context context, List<Order> orderList){
        this.context = context;
        this.orderList = orderList;
    }

    public OrderAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.order_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderAdapter.ViewHolder holder, int position) {
        Order currentOrder = orderList.get(position);

        holder.tvCustomOrderName.setText(currentOrder.getOrdername());
        holder.tvCustomOrderPrice.setText("Rs " + currentOrder.getOrderprice() + "/kg");
        holder.ivorderimg.setImageResource(currentOrder.getOrderimg());

        holder.btnCustomViewDetails.setOnClickListener(v -> {
        });
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView ivorderimg;
        TextView tvCustomOrderName, tvCustomOrderPrice;
        Button btnCustomViewDetails;

        public ViewHolder(View itemView) {
            super(itemView);
            ivorderimg = itemView.findViewById(R.id.ivcustomOrder);
            tvCustomOrderName = itemView.findViewById(R.id.tvCustomOrderName);
            tvCustomOrderPrice = itemView.findViewById(R.id.tvCustomOrderPrice);
            btnCustomViewDetails = itemView.findViewById(R.id.btnCustomOderViewDetails);
        }
    }
}
