package com.example.navigationdrawer.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.navigationdrawer.DeliveryViewModel;
import com.example.navigationdrawer.R;
import com.example.navigationdrawer.databinding.FragmentDeliveriesListBinding;

public class PendingDeliveriesFragment extends Fragment {
    private FragmentDeliveriesListBinding binding;
    private DeliveryAdapter adapter;
    private DeliveryViewModel viewModel;

    @Override
    public android.view.View onCreateView(android.view.LayoutInflater inflater,
                                          android.view.ViewGroup container,
                                          Bundle savedInstanceState) {
        binding = FragmentDeliveriesListBinding.inflate(inflater, container, false);

        adapter = new DeliveryAdapter();
        binding.recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.recyclerView.setAdapter(adapter);

        viewModel = new ViewModelProvider(this).get(DeliveryViewModel.class);
        viewModel.getDeliveriesByStatus("Pending").observe(getViewLifecycleOwner(),
                deliveries -> adapter.setDeliveries(deliveries));

        return binding.getRoot();

//
//        adapter.setOnItemClickListener(delivery -> {
//            Bundle bundle = new Bundle();
//            bundle.putSerializable("delivery", delivery);
//            NavHostFragment.findNavController(this)
//                    .navigate(R.id.action_deliveriesFragment_to_deliveryDetailFragment, bundle);
//        });
    }
}
