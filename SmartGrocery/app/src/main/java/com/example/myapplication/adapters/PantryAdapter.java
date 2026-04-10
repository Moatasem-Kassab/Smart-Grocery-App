package com.example.myapplication.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.MainActivity;
import com.example.myapplication.R;
import com.example.myapplication.models.PantryItem;

import java.util.List;

public class PantryAdapter extends RecyclerView.Adapter<PantryAdapter.ViewHolder> {
    private List<PantryItem> pantryItems;
    private OnItemClickListener onItemClickListener;
    private OnItemLongClickListener onItemLongClickListener;

    public interface OnItemClickListener {
        void onItemClick(PantryItem item);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(PantryItem item);
    }

    public PantryAdapter(List<PantryItem> pantryItems, OnItemClickListener onItemClickListener, OnItemLongClickListener onItemLongClickListener) {
        this.pantryItems = pantryItems;
        this.onItemClickListener = onItemClickListener;
        this.onItemLongClickListener = onItemLongClickListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pantry, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PantryItem item = pantryItems.get(position);
        holder.bind(item);
    }

    @Override
    public int getItemCount() {
        return pantryItems.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView tvName, tvCategory, tvQuantity, tvExpiryDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_item_name);
            tvCategory = itemView.findViewById(R.id.tv_category);
            tvQuantity = itemView.findViewById(R.id.tv_quantity);
            tvExpiryDate = itemView.findViewById(R.id.tv_expiry_date);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && onItemClickListener != null) {
                    onItemClickListener.onItemClick(pantryItems.get(position));
                }
            });

            itemView.setOnLongClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && onItemLongClickListener != null) {
                    onItemLongClickListener.onItemLongClick(pantryItems.get(position));
                    return true;
                }
                return false;
            });
        }

        public void bind(PantryItem item) {
            tvName.setText(item.getName());
            tvCategory.setText(item.getCategory());
            tvQuantity.setText("Qty: " + item.getQuantity());
            
            if (item.getExpiryDate() != null && !item.getExpiryDate().isEmpty()) {
                tvExpiryDate.setText("Expires: " + item.getExpiryDate());
                tvExpiryDate.setVisibility(View.VISIBLE);
            } else {
                tvExpiryDate.setVisibility(View.GONE);
            }

            // Color coding for stock levels
            if (item.isLowStock(MainActivity.threshold)) {
                tvQuantity.setTextColor(itemView.getContext().getResources().getColor(R.color.warning_color));
            } else if (item.getQuantity() == 0) {
                tvQuantity.setTextColor(itemView.getContext().getResources().getColor(R.color.error_color));
            } else {
                tvQuantity.setTextColor(itemView.getContext().getResources().getColor(R.color.success_color));
            }
        }
    }
}
