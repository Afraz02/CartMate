package com.example.cartmate.fragments;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.preference.PreferenceManager;

import com.example.cartmate.Activities.EditProfileActivity;
import com.example.cartmate.Activities.LoginActivity;
import com.example.cartmate.R;

public class ProfileFragment extends Fragment {

    TextView tvName, tvPhone, tvEmail;
    Button btnEditProfile, btnLogout;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        tvName = view.findViewById(R.id.tvName);
        tvPhone = view.findViewById(R.id.tvPhone);
        tvEmail = view.findViewById(R.id.tvEmail);

        btnEditProfile = view.findViewById(R.id.editProfileBtn);
        btnLogout = view.findViewById(R.id.logoutProfileBtn);

        preferences = PreferenceManager.getDefaultSharedPreferences(getContext());
        editor = preferences.edit();

        loadUserData(); // Load data initially

        btnEditProfile.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), EditProfileActivity.class));
        });

        btnLogout.setOnClickListener(v -> {
            editor.clear();
            editor.apply();

            Intent intent = new Intent(getActivity(), LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        loadUserData(); // Refresh data every time fragment becomes visible
    }

    private void loadUserData() {
        String name = preferences.getString("UserName", "-");
        String phone = preferences.getString("UserPhone", "-");
        String email = preferences.getString("UserEmail", "-");

        tvName.setText("Name: " + name);
        tvPhone.setText("Phone: " + phone);
        tvEmail.setText("Email: " + email);
    }
}
