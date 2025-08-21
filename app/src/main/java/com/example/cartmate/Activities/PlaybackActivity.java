package com.example.cartmate.Activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cartmate.R;

public class PlaybackActivity extends AppCompatActivity {

    TextView infoText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_playback);

        infoText = findViewById(R.id.infoText);

        int index = getIntent().getIntExtra("slideIndex", -1);
        infoText.setText("You clicked on slide " + (index + 1));
    }
}
