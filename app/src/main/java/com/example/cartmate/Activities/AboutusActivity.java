package com.example.cartmate.Activities;

import android.net.Uri;
import android.os.Bundle;
import android.widget.MediaController;
import android.widget.VideoView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cartmate.R;

public class AboutusActivity extends AppCompatActivity {

    private VideoView videoView;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aboutus);
        setTitle("About Us");

        videoView = findViewById(R.id.aboutUsVideo);

        String path = "android.resource://" + getPackageName() + "/" + R.raw.about_video;
        Uri uri = Uri.parse(path);

        videoView.setVideoURI(uri);

        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        videoView.setMediaController(mediaController);

        videoView.start(); // Auto play
    }
}
