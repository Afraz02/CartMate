package com.example.cartmate;

import android.content.Intent;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cartmate.Activities.HomeActivity;
import com.example.cartmate.R;
import com.example.cartmate.Common.NetworkDetails;

public class NoInternetActivity extends AppCompatActivity {

    Button retryBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_no_internet);

        retryBtn = findViewById(R.id.retryButton);

        retryBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                NetworkDetails networkDetails = new NetworkDetails();
                if (networkDetails.isConnectedToInternet(NoInternetActivity.this)) {
                    startActivity(new Intent(NoInternetActivity.this, HomeActivity.class));
                    finish();
                }
            }
        });
    }
}
