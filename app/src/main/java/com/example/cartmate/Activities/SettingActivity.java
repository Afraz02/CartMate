package com.example.cartmate.Activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.cartmate.R;

public class SettingActivity extends AppCompatActivity {

    EditText usernameInput, emailInput;
    Switch notificationSwitch;
    Button saveButton, changePasswordButton, logoutButton;

    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setting);

        usernameInput = findViewById(R.id.usernameInput);
        emailInput = findViewById(R.id.emailInput);
        notificationSwitch = findViewById(R.id.notificationSwitch);
        saveButton = findViewById(R.id.saveButton);
        changePasswordButton = findViewById(R.id.changePasswordButton);
        logoutButton = findViewById(R.id.logoutButton);

        sharedPreferences = getSharedPreferences("CartMatePrefs", MODE_PRIVATE);

        loadSavedData();

        saveButton.setOnClickListener(v -> {
            String username = usernameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();
            boolean notifications = notificationSwitch.isChecked();

            if (TextUtils.isEmpty(username) || TextUtils.isEmpty(email)) {
                Toast.makeText(this, "Fields cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString("username", username);
            editor.putString("email", email);
            editor.putBoolean("notifications", notifications);
            editor.apply();

            Toast.makeText(this, "Settings saved locally", Toast.LENGTH_SHORT).show();
        });

        changePasswordButton.setOnClickListener(v -> {
            Toast.makeText(this, "Password change not available offline", Toast.LENGTH_SHORT).show();
        });

        logoutButton.setOnClickListener(v -> {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.clear();
            editor.apply();

            Toast.makeText(this, "Logged out", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }

    private void loadSavedData() {
        String username = sharedPreferences.getString("username", "");
        String email = sharedPreferences.getString("email", "");
        boolean notifications = sharedPreferences.getBoolean("notifications", false);

        usernameInput.setText(username);
        emailInput.setText(email);
        notificationSwitch.setChecked(notifications);
    }
}
