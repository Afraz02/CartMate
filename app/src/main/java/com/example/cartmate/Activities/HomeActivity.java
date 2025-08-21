package com.example.cartmate.Activities;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.os.Handler;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import com.example.cartmate.Common.NetworkChangeListner;
import com.example.cartmate.Common.NetworkDetails;
import com.example.cartmate.NoInternetActivity;
import com.example.cartmate.R;
import com.example.cartmate.fragments.CartFragment;
import com.example.cartmate.fragments.HomeFragment;
import com.example.cartmate.fragments.OrderFragment;
import com.example.cartmate.fragments.ProfileFragment;
import com.example.cartmate.fragments.SearchFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class HomeActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener {

    public boolean doubletap = false;

    BottomNavigationView bottomNavigationView;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    HomeFragment homeFragment = new HomeFragment();
    SearchFragment searchFragment = new SearchFragment();
    CartFragment cartFragment = new CartFragment();
    OrderFragment orderFragment = new OrderFragment();
    ProfileFragment profileFragment = new ProfileFragment();

    // For internet connectivity alert
    NetworkChangeListner networkChangeListner = new NetworkChangeListner();
    private boolean isReceiverRegistered = false;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        setTitle("Home");

        preferences = getSharedPreferences("loginPrefs", MODE_PRIVATE);
        editor = preferences.edit();

        boolean isfirsttime = preferences.getBoolean("isfirsttime", true);
        if (isfirsttime) {
            welcome();
        }

        bottomNavigationView = findViewById(R.id.bottomNavigation);
        bottomNavigationView.setOnNavigationItemSelectedListener(this);
        bottomNavigationView.setSelectedItemId(R.id.nav_home);
    }

    public void welcome() {
        Toast.makeText(this, "Welcome to CartMate!", Toast.LENGTH_LONG).show();
        editor.putBoolean("isfirsttime", false).apply();
    }

    // Menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.home_menu, menu);

        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#F76B00")));
        }

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.nav_profile) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, profileFragment).commit();
            Toast.makeText(this, "Profile opened", Toast.LENGTH_SHORT).show();

        } else if (id == R.id.menu_settings) {
            startActivity(new Intent(this, SettingActivity.class));

        } else if (id == R.id.menu_contact) {
            startActivity(new Intent(this, ContactusActivity.class));

        } else if (id == R.id.menu_about) {
            startActivity(new Intent(this, AboutusActivity.class));

        } else if (id == R.id.menu_logout) {
            // Direct logout without dialog
            editor.putBoolean("isLoggedIn", false);
            editor.apply();
            Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();

        } else if (id == R.id.menu_notification) {
            startActivity(new Intent(this, NotificationsActivity.class));

        } else if (id == R.id.menu_scanner) {
            Intent i = new Intent(HomeActivity.this, MyQRCodeActivity.class);
            startActivity(i);
        }

        return super.onOptionsItemSelected(item);
    }

    @SuppressLint("GestureBackNavigation")
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        if (doubletap) {
            finishAffinity();
        } else {
            Toast.makeText(this, "Press again to exit", Toast.LENGTH_SHORT).show();
            doubletap = true;
            new Handler().postDelayed(() -> doubletap = false, 2000);
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
        int id = menuItem.getItemId();
        if (id == R.id.nav_home) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, homeFragment).commit();
        } else if (id == R.id.nav_search) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, searchFragment).commit();
        } else if (id == R.id.nav_cart) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, cartFragment).commit();
        } else if (id == R.id.nav_orders) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, orderFragment).commit();
        } else if (id == R.id.nav_profile) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, profileFragment).commit();
        }
        return true;
    }

}
