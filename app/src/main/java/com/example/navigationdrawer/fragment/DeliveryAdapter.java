package com.example.navigationdrawer.fragment;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.navigationdrawer.databinding.ItemDeliveryBinding;
import com.example.navigationdrawer.entity.Delivery;

import java.util.ArrayList;
import java.util.List;

public class DeliveryAdapter extends RecyclerView.Adapter<DeliveryAdapter.DeliveryViewHolder>{
    private List<Delivery> deliveries = new ArrayList<>();
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Delivery delivery);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setDeliveries(List<Delivery> deliveries) {
        this.deliveries = deliveries;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public DeliveryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemDeliveryBinding binding = ItemDeliveryBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
        return new DeliveryViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull DeliveryViewHolder holder, int position) {
        Delivery delivery = deliveries.get(position);
        holder.bind(delivery);
    }

    @Override
    public int getItemCount() {
        return deliveries.size();
    }

    class DeliveryViewHolder extends RecyclerView.ViewHolder {
        private final ItemDeliveryBinding binding;

        DeliveryViewHolder(ItemDeliveryBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Delivery delivery) {
            binding.tvCustomerName.setText(delivery.getCustomerName());
            binding.tvAddress.setText(delivery.getAddress());
            binding.tvStatus.setText(delivery.getStatus());

            itemView.setOnClickListener(v -> {
                if (listener != null) listener.onItemClick(delivery);
            });
        }
    }
}
