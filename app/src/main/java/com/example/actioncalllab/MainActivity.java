package com.example.actioncalllab;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    // Unique request code for the CALL_PHONE permission
    private static final int REQ_CALL_PHONE = 101;

    EditText edtPhone;
    Button btnCall;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtPhone = findViewById(R.id.edtPhone);
        btnCall = findViewById(R.id.btnCall);

        btnCall.setOnClickListener(v -> {
            String phone = edtPhone.getText().toString().trim();

            // 1. Input Validation: Check for empty number
            if (phone.isEmpty()) {
                Toast.makeText(this, "Please enter a phone number.", Toast.LENGTH_SHORT).show();
                return;
            }

            // 2. Check if CALL_PHONE permission is already granted
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CALL_PHONE)
                    == PackageManager.PERMISSION_GRANTED) {

                // Permission is granted, proceed to make the call
                makeCall(phone);
            } else {
                // Permission is NOT granted, request runtime permission
                ActivityCompat.requestPermissions(
                        this,
                        new String[]{Manifest.permission.CALL_PHONE},
                        REQ_CALL_PHONE
                );
            }
        });
    }

    // Method to initiate the ACTION_CALL intent
    private void makeCall(String phone) {
        // ACTION_CALL requires CALL_PHONE permission
        Intent intent = new Intent(Intent.ACTION_CALL);
        intent.setData(Uri.parse("tel:" + phone));
        startActivity(intent);
    }

    // 3. Handle the result of the runtime permission request
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == REQ_CALL_PHONE) {
            // Check if permission was granted
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Permission granted, re-check input and make the call
                String phone = edtPhone.getText().toString().trim();
                if (!phone.isEmpty()) {
                    makeCall(phone);
                }
            } else {
                // Permission denied, show a Toast
                Toast.makeText(this, "CALL_PHONE permission denied.", Toast.LENGTH_SHORT).show();
            }
        }
    }
}