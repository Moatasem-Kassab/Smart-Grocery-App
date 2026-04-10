package com.example.myapplication.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.models.Offer;

import java.util.List;

public class OffersAdapter extends RecyclerView.Adapter<OffersAdapter.ViewHolder> {
    private List<Offer> offers;
    private OnItemClickListener onItemClickListener;
    private OnItemLongClickListener onItemLongClickListener;

    public interface OnItemClickListener {
        void onItemClick(Offer offer);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Offer offer);
    }

    public OffersAdapter(List<Offer> offers, OnItemClickListener onItemClickListener, OnItemLongClickListener onItemLongClickListener) {
        this.offers = offers;
        this.onItemClickListener = onItemClickListener;
        this.onItemLongClickListener = onItemLongClickListener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_offer, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Offer offer = offers.get(position);
        holder.bind(offer);
    }

    @Override
    public int getItemCount() {
        return offers.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        private TextView tvItemName, tvStoreName, tvDiscount, tvValidUntil;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tv_item_name);
            tvStoreName = itemView.findViewById(R.id.tv_store_name);
            tvDiscount = itemView.findViewById(R.id.tv_discount);
            tvValidUntil = itemView.findViewById(R.id.tv_valid_until);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && onItemClickListener != null) {
                    onItemClickListener.onItemClick(offers.get(position));
                }
            });

            itemView.setOnLongClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && onItemLongClickListener != null) {
                    onItemLongClickListener.onItemLongClick(offers.get(position));
                    return true;
                }
                return false;
            });
        }

        public void bind(Offer offer) {
            tvItemName.setText(offer.getItemName());
            tvStoreName.setText(offer.getStoreName());
            tvDiscount.setText(offer.getDiscount());
            tvValidUntil.setText("Valid until: " + offer.getValidUntil());
        }
    }
}
