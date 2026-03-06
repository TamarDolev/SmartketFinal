package com.example.smartketfinal.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.smartketfinal.R;
import com.example.smartketfinal.model.ProductComparison;

import java.util.ArrayList;

public class ProductComparisonAdapter extends RecyclerView.Adapter<ProductComparisonAdapter.ComparisonViewHolder> {

    private ArrayList<ProductComparison> comparisons;

    public ProductComparisonAdapter(ArrayList<ProductComparison> comparisons) {
        this.comparisons = comparisons;
    }

    @NonNull
    @Override
    public ComparisonViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_product_comparison, parent, false);

        return new ComparisonViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ComparisonViewHolder holder, int position) {
        ProductComparison item = comparisons.get(position);

        holder.tvProductName.setText(item.getProductName());

        holder.tvCurrentInfo.setText(
                "Current: " + item.getCurrentBrand() + " - ₪" + item.getCurrentPrice()
        );

        holder.tvAlternativeInfo.setText(
                "Alternative: " + item.getAlternativeBrand() + " - ₪" + item.getAlternativePrice()
        );

        holder.tvStoreName.setText("Store: " + item.getStoreName());

        if (item.isExpensive()) {
            holder.tvExpensiveLabel.setVisibility(View.VISIBLE);
            holder.layoutComparisonItem.setBackgroundColor(0xFFFFEBEE);
        } else {
            holder.tvExpensiveLabel.setVisibility(View.GONE);
            holder.layoutComparisonItem.setBackgroundColor(0xFFFFFFFF);
        }
    }

    @Override
    public int getItemCount() {
        return comparisons.size();
    }

    public static class ComparisonViewHolder extends RecyclerView.ViewHolder {

        TextView tvProductName;
        TextView tvCurrentInfo;
        TextView tvAlternativeInfo;
        TextView tvStoreName;
        TextView tvExpensiveLabel;
        LinearLayout layoutComparisonItem;

        public ComparisonViewHolder(@NonNull View itemView) {
            super(itemView);

            tvProductName = itemView.findViewById(R.id.tvProductName);
            tvCurrentInfo = itemView.findViewById(R.id.tvCurrentInfo);
            tvAlternativeInfo = itemView.findViewById(R.id.tvAlternativeInfo);
            tvStoreName = itemView.findViewById(R.id.tvStoreName);
            tvExpensiveLabel = itemView.findViewById(R.id.tvExpensiveLabel);
            layoutComparisonItem = itemView.findViewById(R.id.layoutComparisonItem);
        }
    }
}