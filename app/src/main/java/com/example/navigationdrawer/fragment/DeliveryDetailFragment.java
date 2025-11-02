package com.example.navigationdrawer.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import com.example.navigationdrawer.DeliveryViewModel;
import com.example.navigationdrawer.R;
import com.example.navigationdrawer.databinding.FragmentDeliveryDetailBinding;
import com.example.navigationdrawer.entity.Delivery;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link DeliveryDetailFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class DeliveryDetailFragment extends Fragment {

    private FragmentDeliveryDetailBinding binding;
    private DeliveryViewModel viewModel;
    private Delivery delivery;

    public DeliveryDetailFragment() {
        // Required empty public constructor
    }

    public static DeliveryDetailFragment newInstance(String param1, String param2) {
        DeliveryDetailFragment fragment = new DeliveryDetailFragment();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentDeliveryDetailBinding.inflate(inflater, container, false);
        viewModel = new ViewModelProvider(this).get(DeliveryViewModel.class);

        if (getArguments() != null) {
            delivery = (Delivery) getArguments().getSerializable("delivery");
            if (delivery != null) showDeliveryDetails(delivery);
        }

        setupStatusSpinner();

        binding.btnSave.setOnClickListener(v -> {
            String newStatus = binding.spinnerStatus.getSelectedItem().toString();
            delivery.setStatus(newStatus);
            viewModel.update(delivery);
            Toast.makeText(getContext(), "Delivery updated!", Toast.LENGTH_SHORT).show();
        });

        return binding.getRoot();
    }

    private void showDeliveryDetails(Delivery delivery) {
        binding.tvCustomerName.setText(delivery.getCustomerName());
        binding.tvAddress.setText(delivery.getAddress());
        binding.tvPhone.setText(delivery.getPhone());
        binding.tvDate.setText(delivery.getDate());
    }

    private void setupStatusSpinner() {
        String[] statuses = {"Pending", "In Progress", "Completed"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(getContext(),
                android.R.layout.simple_spinner_dropdown_item, statuses);
        binding.spinnerStatus.setAdapter(adapter);

        if (delivery != null) {
            int position = adapter.getPosition(delivery.getStatus());
            binding.spinnerStatus.setSelection(position);
        }
    }
}