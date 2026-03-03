package com.example.myapplication;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView tvNumTemp;
    Button btnWeather;
    EditText etPhoneNumberMain;
    EditText etMsgBosyMain;
    Button btnSendSMSMain;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        connectComponents();
    }

    private void connectComponents() {
        tvNumTemp = findViewById(R.id.tvtepmain);
        btnWeather = findViewById(R.id.btnWeather);
        etPhoneNumberMain = findViewById(R.id.etPhoneNumberMain);
        etMsgBosyMain = findViewById(R.id.etMsgBosyMain);
        btnSendSMSMain = findViewById(R.id.btnSendSMSMain);
        btnSendSMSMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String phoneNumber = etPhoneNumberMain.getText().toString();
                String message = etMsgBosyMain.getText().toString();

                if (!phoneNumber.isEmpty() && !message.isEmpty()) {

                    // solution 1: using external sms application
                    sendSmsWithIntent(phoneNumber, message);

                    // solution 2: using direct send message function
                    SmsManager smsManager = SmsManager.getDefault();
                    smsManager.sendTextMessage(phoneNumber, null, message, null, null);
                }
                else
                {
                    Toast.makeText(getApplication() ,"Some fields are empty", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    public void sendSmsWithIntent(String phoneNumber, String message) {
        Intent smsIntent = new Intent(Intent.ACTION_SENDTO);
        smsIntent.setData(Uri.parse("smsto:" + phoneNumber));
        smsIntent.putExtra("sms_body", message);
        try {
            startActivity(smsIntent);
        } catch (Exception ex) {
            Toast.makeText(this, "SMS failed", Toast.LENGTH_SHORT).show();
        }
    }

    public void showWeather(View view) {
        tvNumTemp.setText("30");

    }

}