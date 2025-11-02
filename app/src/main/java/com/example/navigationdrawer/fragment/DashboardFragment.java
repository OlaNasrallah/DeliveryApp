package com.example.navigationdrawer.fragment;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.navigationdrawer.DeliveryViewModel;
import com.example.navigationdrawer.R;
import com.example.navigationdrawer.databinding.FragmentDashboardBinding;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link DashboardFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class DashboardFragment extends Fragment {

    private FragmentDashboardBinding binding;
    private DeliveryViewModel viewModel;


    public DashboardFragment() {
        // Required empty public constructor
    }


    public static DashboardFragment newInstance(String param1) {
        DashboardFragment fragment = new DashboardFragment();
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentDashboardBinding.inflate(inflater, container, false);
        viewModel = new ViewModelProvider(this).get(DeliveryViewModel.class);

        observeStats();

        return binding.getRoot();
    }


    private void observeStats() {
        viewModel.getTotalCount().observe(getViewLifecycleOwner(),
                count -> binding.tvTotal.setText(String.valueOf(count)));

        viewModel.getPendingCount().observe(getViewLifecycleOwner(),
                count -> binding.tvPending.setText(String.valueOf(count)));

        viewModel.getInProgressCount().observe(getViewLifecycleOwner(),
                count -> binding.tvInProgress.setText(String.valueOf(count)));

        viewModel.getCompletedCount().observe(getViewLifecycleOwner(),
                count -> binding.tvCompleted.setText(String.valueOf(count)));
    }
}