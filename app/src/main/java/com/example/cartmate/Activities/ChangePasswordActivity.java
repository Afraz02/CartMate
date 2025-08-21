package com.example.cartmate.Activities;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.example.cartmate.R;

public class ChangePasswordActivity extends AppCompatActivity {

    EditText currentPassword, newPassword, confirmPassword;
    Button changePasswordBtn;
    ProgressBar progressBar;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_password);

        currentPassword = findViewById(R.id.editCurrentPassword);
        newPassword = findViewById(R.id.editNewPassword);
        confirmPassword = findViewById(R.id.editConfirmPassword);
        changePasswordBtn = findViewById(R.id.btnChangePassword);
        progressBar = findViewById(R.id.progressBar);

        preferences = getSharedPreferences("user_data", MODE_PRIVATE);

        changePasswordBtn.setOnClickListener(v -> changePassword());
    }

    private void changePassword() {
        String oldPass = currentPassword.getText().toString().trim();
        String newPass = newPassword.getText().toString().trim();
        String confirmPass = confirmPassword.getText().toString().trim();

        String savedPassword = preferences.getString("user_password", "");

        if (TextUtils.isEmpty(oldPass) || TextUtils.isEmpty(newPass) || TextUtils.isEmpty(confirmPass)) {
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!oldPass.equals(savedPassword)) {
            Toast.makeText(this, "Current password is incorrect", Toast.LENGTH_SHORT).show();
            return;
        }

        if (newPass.length() < 6) {
            Toast.makeText(this, "New password must be at least 6 characters", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!newPass.equals(confirmPass)) {
            Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);

        SharedPreferences.Editor editor = preferences.edit();
        editor.putString("user_password", newPass);
        editor.apply();

        progressBar.setVisibility(View.GONE);
        Toast.makeText(this, "Password changed successfully", Toast.LENGTH_SHORT).show();
        finish();
    }
}
