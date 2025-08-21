package com.example.cartmate.Activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cartmate.R;

public class HelpActivity extends AppCompatActivity {

    Button contactSupportBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_help);

        contactSupportBtn = findViewById(R.id.btnContactSupport);

        contactSupportBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_SENDTO);
                intent.setData(Uri.parse("mailto:")); // only email apps should handle this
                intent.putExtra(Intent.EXTRA_EMAIL, new String[]{"support@cartmate.com"});
                intent.putExtra(Intent.EXTRA_SUBJECT, "Help Needed - Cart Mate");
                intent.putExtra(Intent.EXTRA_TEXT, "Hi, I need help with...");

                if (intent.resolveActivity(getPackageManager()) != null) {
                    startActivity(intent);
                }
            }
        });
    }
}
