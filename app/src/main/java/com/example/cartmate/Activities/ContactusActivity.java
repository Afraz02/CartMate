package com.example.cartmate.Activities;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cartmate.R;

public class ContactusActivity extends AppCompatActivity {

    private EditText contactName, contactMobile, contactEmail, contactMessage;
    private Button sendSmsButton, sendEmailButton;

    private static final String FIXED_PHONE_NUMBER = "8208187488";
    private static final String FIXED_EMAIL_ADDRESS = "mountreachsolution@gmail.com";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contactus);

        contactName = findViewById(R.id.contactName);
        contactMobile = findViewById(R.id.contactMobile);
        contactEmail = findViewById(R.id.contactEmail);
        contactMessage = findViewById(R.id.contactMessage);

        sendSmsButton = findViewById(R.id.sendButton);
        sendEmailButton = findViewById(R.id.sendEmailButton);

        sendSmsButton.setOnClickListener(v -> {
            String message = contactMessage.getText().toString().trim();

            if (TextUtils.isEmpty(message)) {
                Toast.makeText(this, "Please enter your message", Toast.LENGTH_SHORT).show();
                return;
            }

            sendSmsMessage(message);
        });

        sendEmailButton.setOnClickListener(v -> {
            String name = contactName.getText().toString().trim();
            String mobile = contactMobile.getText().toString().trim();
            String email = contactEmail.getText().toString().trim();
            String message = contactMessage.getText().toString().trim();

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(mobile) || TextUtils.isEmpty(email) || TextUtils.isEmpty(message)) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            sendEmailMessage(name, mobile, email, message);
        });
    }

    private void sendSmsMessage(String message) {
        try {
            SmsManager smsManager = SmsManager.getDefault();
            smsManager.sendTextMessage(FIXED_PHONE_NUMBER, null, message, null, null);

            Toast.makeText(this, "Message sent successfully!", Toast.LENGTH_SHORT).show();
            clearFields();
        } catch (Exception e) {
            Toast.makeText(this, "SMS sending failed", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void sendEmailMessage(String name, String mobile, String email, String message) {
        try {
            Intent emailIntent = new Intent(Intent.ACTION_SEND);
            emailIntent.setType("message/rfc822");     //Only Email App Should Handle This
            emailIntent.setPackage("com.google.android.gm");

            emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{FIXED_EMAIL_ADDRESS});
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "CartMate Support Message from: " + email);
            emailIntent.putExtra(Intent.EXTRA_TEXT,
                    "Name: " + name +
                            "\nMobile: " + mobile +
                            "\nEmail: " + email +
                            "\n\nMessage:\n" + message);

            startActivity(emailIntent);
            clearFields();
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "Gmail app not installed", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Failed to send email", Toast.LENGTH_SHORT).show();
            e.printStackTrace();
        }
    }

    private void clearFields() {
        contactName.setText("");
        contactMobile.setText("");
        contactEmail.setText("");
        contactMessage.setText("");
    }
}
