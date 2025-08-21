package com.example.cartmate.Activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;
import androidx.preference.PreferenceManager;

import com.example.cartmate.R;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;
import com.journeyapps.barcodescanner.BarcodeEncoder;

public class MyQRCodeActivity extends AppCompatActivity {

    ImageView qrid;
    Button btnqrscanner;
    TextView tvscaner;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_qrcode);

        qrid = findViewById(R.id.qrid);
        btnqrscanner = findViewById(R.id.btnqrscanner);
        tvscaner = findViewById(R.id.tvscaner);


        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();



        try {
            String qrData = preferences.getString("username", "");
            if (qrData.isEmpty()) {
                Toast.makeText(this, "No username found!", Toast.LENGTH_SHORT).show();
                return;
            }

            BarcodeEncoder barcodeEncoder = new BarcodeEncoder();
            Bitmap bitmap = barcodeEncoder.encodeBitmap(qrData, BarcodeFormat.QR_CODE, 400, 400);
            qrid.setImageBitmap(bitmap);
        } catch (Exception e) {
            Toast.makeText(this, "Error generating QR: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }

        btnqrscanner.setOnClickListener(v -> {
            IntentIntegrator intentIntegrator = new IntentIntegrator(MyQRCodeActivity.this);
            intentIntegrator.setPrompt("Scan QR Code");
            intentIntegrator.setOrientationLocked(true);
            intentIntegrator.setBeepEnabled(true);
            intentIntegrator.setTorchEnabled(true);
            intentIntegrator.initiateScan();
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);
        super.onActivityResult(requestCode, resultCode, data);

        if (result != null) {
            if (result.getContents() != null) {
                tvscaner.setText("Scanned: " + result.getContents());
                Toast.makeText(this, "Scanned: "+ result.getContents(), Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Scan cancelled", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
