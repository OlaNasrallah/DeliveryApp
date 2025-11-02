package com.example.navigationdrawer;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.navigationdrawer.fragment.CompletedDeliveriesFragment;
import com.example.navigationdrawer.fragment.DashboardFragment;
import com.example.navigationdrawer.fragment.DeliveriesFragment;
import com.example.navigationdrawer.fragment.InProgressDeliveriesFragment;
import com.example.navigationdrawer.fragment.PendingDeliveriesFragment;
import com.example.navigationdrawer.fragment.ProfileFragment;
import com.example.navigationdrawer.fragment.SettingsFragment;

public class DeliveryPagerAdapter extends FragmentStateAdapter {

    public DeliveryPagerAdapter(@NonNull Fragment fragment) {
        super(fragment);
    }
    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return new PendingDeliveriesFragment();
            case 1: return new InProgressDeliveriesFragment();
            case 2: return new CompletedDeliveriesFragment();
            default: return new PendingDeliveriesFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
