package com.example.myapplication.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.models.GroceryItem;

import java.util.List;

public class GroceryListAdapter extends RecyclerView.Adapter<GroceryListAdapter.ViewHolder> {
    private List<GroceryItem> groceryItems;
    private OnItemClickListener onItemClickListener;
    private OnItemLongClickListener onItemLongClickListener;

    public interface OnItemClickListener {
        void onItemClick(GroceryItem item);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(GroceryItem item);
    }

    public GroceryListAdapter(List<GroceryItem> groceryItems, OnItemClickListener onItemClickListener, OnItemLongClickListener onItemLongClickListener) {
        this.groceryItems = groceryItems;
        this.onItemClickListener = onItemClickListener;
        this.onItemLongClickListener = onItemLongClickListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_grocery, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        GroceryItem item = groceryItems.get(position);
        holder.bind(item);
    }

    @Override
    public int getItemCount() {
        return groceryItems.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView tvName, tvCategory, tvQuantity, tvNotes;
        private CheckBox checkBox;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_item_name);
            tvCategory = itemView.findViewById(R.id.tv_category);
            tvQuantity = itemView.findViewById(R.id.tv_quantity);
            tvNotes = itemView.findViewById(R.id.tv_notes);
            checkBox = itemView.findViewById(R.id.checkbox_purchased);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && onItemClickListener != null) {
                    onItemClickListener.onItemClick(groceryItems.get(position));
                }
            });

            itemView.setOnLongClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && onItemLongClickListener != null) {
                    onItemLongClickListener.onItemLongClick(groceryItems.get(position));
                    return true;
                }
                return false;
            });

            checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION) {
                    GroceryItem item = groceryItems.get(position);
                    item.setPurchased(isChecked);
                    // TODO: Update database
                }
            });
        }

        public void bind(GroceryItem item) {
            tvName.setText(item.getName());
            tvCategory.setText(item.getCategory());
            tvQuantity.setText("Qty: " + item.getQuantity());
            
            if (item.getNotes() != null && !item.getNotes().isEmpty()) {
                tvNotes.setText(item.getNotes());
                tvNotes.setVisibility(View.VISIBLE);
            } else {
                tvNotes.setVisibility(View.GONE);
            }

            checkBox.setChecked(item.isPurchased());

            // Apply strikethrough if purchased
            if (item.isPurchased()) {
                tvName.setPaintFlags(tvName.getPaintFlags() | android.graphics.Paint.STRIKE_THRU_TEXT_FLAG);
                tvCategory.setPaintFlags(tvCategory.getPaintFlags() | android.graphics.Paint.STRIKE_THRU_TEXT_FLAG);
                tvQuantity.setPaintFlags(tvQuantity.getPaintFlags() | android.graphics.Paint.STRIKE_THRU_TEXT_FLAG);
            } else {
                tvName.setPaintFlags(tvName.getPaintFlags() & (~android.graphics.Paint.STRIKE_THRU_TEXT_FLAG));
                tvCategory.setPaintFlags(tvCategory.getPaintFlags() & (~android.graphics.Paint.STRIKE_THRU_TEXT_FLAG));
                tvQuantity.setPaintFlags(tvQuantity.getPaintFlags() & (~android.graphics.Paint.STRIKE_THRU_TEXT_FLAG));
            }
        }
    }
}
