package com.example.cartmate.Activities;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.preference.PreferenceManager;

import com.example.cartmate.R;

public class EditProfileActivity extends AppCompatActivity {

    EditText edtName, edtEmail, edtPhone;
    Button btnUpdateChanges;
    TextView txtDeleteAccount;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        edtName = findViewById(R.id.etName);
        edtEmail = findViewById(R.id.etEmail);
        edtPhone = findViewById(R.id.etPhone);
        btnUpdateChanges = findViewById(R.id.btnSave);
        txtDeleteAccount = findViewById(R.id.deleteAccountBtn);

        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        // Load existing data into EditTexts
        edtName.setText(preferences.getString("UserName", ""));
        edtEmail.setText(preferences.getString("UserEmail", ""));
        edtPhone.setText(preferences.getString("UserPhone", ""));

        btnUpdateChanges.setOnClickListener(v -> {
            // Save updated data
            String name = edtName.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String phone = edtPhone.getText().toString().trim();

            editor.putString("UserName", name);
            editor.putString("UserEmail", email);
            editor.putString("UserPhone", phone);
            editor.apply();

            Toast.makeText(EditProfileActivity.this, "Profile updated successfully", Toast.LENGTH_SHORT).show();

            // Finish this activity to return to ProfileFragment
            finish();
        });

        txtDeleteAccount.setOnClickListener(v -> {
            // Show confirmation dialog
            new AlertDialog.Builder(EditProfileActivity.this)
                    .setTitle("Delete Account")
                    .setMessage("Are you sure you want to delete your account? This action cannot be undone.")
                    .setPositiveButton("Delete", (dialog, which) -> {
                        // Clear all shared preferences
                        editor.clear();
                        editor.apply();

                        // Redirect to SignupActivity (replace with your signup activity class)
                        Intent intent = new Intent(EditProfileActivity.this, SignupActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    })
                    .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                    .show();
        });
    }
}
