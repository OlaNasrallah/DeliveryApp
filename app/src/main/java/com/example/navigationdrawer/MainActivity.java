package com.example.navigationdrawer;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.navigationdrawer.databinding.ActivityMainBinding;
import com.example.navigationdrawer.fragment.DashboardFragment;
import com.example.navigationdrawer.fragment.DeliveriesFragment;
import com.example.navigationdrawer.fragment.ProfileFragment;
import com.example.navigationdrawer.fragment.SettingsFragment;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    ActivityMainBinding binding;
    ActionBarDrawerToggle toggle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

//        getSupportActionBar().hide();
        setSupportActionBar(binding.toolbar);

        toggle=new ActionBarDrawerToggle(this,
                binding.drawerLayout,
                binding.toolbar,
                R.string.open_drawer_text,
                R.string.close_drawer_text);

        binding.drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        toggle.getDrawerArrowDrawable().setColor(getResources().getColor(android.R.color.white));


        getSupportFragmentManager().beginTransaction().add(R.id.fragment_container,
                DashboardFragment.newInstance("Dashboard")).commit();

        binding.navView.setCheckedItem(R.id.nav_dashboard);

        binding.navView.setNavigationItemSelectedListener(this);



        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    binding.drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false); // مهم جدًا حتى ما يصير Loop
                    MainActivity.super.onBackPressed();
                }
            }
        });
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.nav_dashboard) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container,
                    DashboardFragment.newInstance("Dashboard")).commit();
            binding.navView.setCheckedItem(R.id.nav_dashboard);
            binding.drawerLayout.closeDrawer(GravityCompat.START);

        } else if (menuItem.getItemId() == R.id.nav_deliveries) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container,
                    DeliveriesFragment.newInstance("deliveries")).commit();
            binding.navView.setCheckedItem(R.id.nav_deliveries);
            binding.drawerLayout.closeDrawer(GravityCompat.START);


        } else if (menuItem.getItemId() == R.id.nav_profile) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container,
                    ProfileFragment.newInstance("profile")).commit();
            binding.navView.setCheckedItem(R.id.nav_profile);
            binding.drawerLayout.closeDrawer(GravityCompat.START);

        } else if (menuItem.getItemId() == R.id.nav_settings) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container,
                    SettingsFragment.newInstance("settings")).commit();
            binding.navView.setCheckedItem(R.id.nav_settings);
            binding.drawerLayout.closeDrawer(GravityCompat.START);

        } else if (menuItem.getItemId() == R.id.logoutItem) {
            Toast.makeText(this, "logout ", Toast.LENGTH_SHORT).show();
            binding.drawerLayout.closeDrawer(GravityCompat.START);
        }
        return true;
    }

}