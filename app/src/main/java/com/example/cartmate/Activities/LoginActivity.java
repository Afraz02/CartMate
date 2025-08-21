package com.example.cartmate.Activities;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cartmate.Common.NetworkChangeListner;
import com.example.cartmate.Common.NetworkDetails;
import com.example.cartmate.Database.DBHelper;
import com.example.cartmate.R;

public class LoginActivity extends AppCompatActivity {

    private EditText usernameInput, passwordInput;
    private Button loginButton;
    private CheckBox showPasswordCheckbox;
    private TextView signupLink;
    private ImageView cartmate_logo;
    private SharedPreferences preferences;
    private SharedPreferences.Editor editor;
    private DBHelper dbHelper;

    NetworkDetails networkDetails = new NetworkDetails();
    NetworkChangeListner networkChangeListner = new NetworkChangeListner();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Check if already logged in
        preferences = getSharedPreferences("loginPrefs", MODE_PRIVATE);
        editor = preferences.edit();
        if (preferences.getBoolean("isLoggedIn", false)) {
            startActivity(new Intent(LoginActivity.this, HomeActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_login);

        // Initialize views
        usernameInput = findViewById(R.id.usernameInput);
        passwordInput = findViewById(R.id.passwordInput);
        loginButton = findViewById(R.id.loginButton);
        showPasswordCheckbox = findViewById(R.id.showPasswordCheckbox);
        signupLink = findViewById(R.id.signupLink);
        cartmate_logo = findViewById(R.id.cartLogo);

        dbHelper = new DBHelper(this);
        TextView tvTerms = findViewById(R.id.tvTerms);
        tvTerms.setOnClickListener(v -> {
            String url = "https://www.swiggy.com/terms";
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(intent);
        });


        // Logo entrance animation
        animateLogoEntrance();

        // Toggle password visibility
        showPasswordCheckbox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                passwordInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            } else {
                passwordInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            }
            passwordInput.setSelection(passwordInput.getText().length());
        });

        // Navigate to Signup
        signupLink.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, SignupActivity.class));
        });

        // Login button click
        loginButton.setOnClickListener(v -> {
            String username = usernameInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();

            if (username.isEmpty()) {
                Toast.makeText(this, "Username cannot be empty", Toast.LENGTH_SHORT).show();
            } else if (username.length() < 8) {
                Toast.makeText(this, "Username must be at least 8 characters", Toast.LENGTH_SHORT).show();
            } else if (password.isEmpty()) {
                Toast.makeText(this, "Password cannot be empty", Toast.LENGTH_SHORT).show();
            } else if (password.length() < 6) {
                Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
            } else {
                boolean isValid = dbHelper.checkLogin(username, password);
                if (isValid) {
                    editor.putBoolean("isLoggedIn", true);
                    editor.putString("username", username);
                    editor.apply();

                    animateLogoExit(() -> {
                        Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
                        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(intent);
                        finish();
                    });
                } else {
                    Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void animateLogoEntrance() {
        ObjectAnimator slideIn = ObjectAnimator.ofFloat(cartmate_logo, "translationX", -500f, 0f);
        ObjectAnimator fadeIn = ObjectAnimator.ofFloat(cartmate_logo, "alpha", 0f, 1f);
        AnimatorSet enterSet = new AnimatorSet();
        enterSet.setDuration(800);
        enterSet.playTogether(slideIn, fadeIn);
        enterSet.start();
    }

    private void animateLogoExit(Runnable onAnimationEnd) {
        ObjectAnimator slideOut = ObjectAnimator.ofFloat(cartmate_logo, "translationX", 0f, 500f);
        ObjectAnimator fadeOut = ObjectAnimator.ofFloat(cartmate_logo, "alpha", 1f, 0f);
        AnimatorSet exitSet = new AnimatorSet();
        exitSet.setDuration(600);
        exitSet.playTogether(slideOut, fadeOut);
        exitSet.addListener(new android.animation.AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                onAnimationEnd.run();
            }
        });
        exitSet.start();
    }

    @Override
    protected void onStart() {
        super.onStart();
        // Register listener for network changes
        IntentFilter intentFilter = new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);
        registerReceiver(networkChangeListner, intentFilter);
    }

    @Override
    protected void onStop() {
        super.onStop();
        try {
            unregisterReceiver(networkChangeListner);
        } catch (IllegalArgumentException e) {

        }
    }

}
