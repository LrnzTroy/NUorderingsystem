package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegProfile extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_reg_profile);

        Bundle accInfo = getIntent().getExtras();

        String username = accInfo.getString("username", "");
        String address = accInfo.getString("address", "");
        String email = accInfo.getString("email", "");
        String phone = accInfo.getString("phone", "");
        String password = accInfo.getString("password", "");

        Intent confirm = new Intent(RegProfile.this, AccConfirmation.class);

        TextView prntUser = findViewById(R.id.prntUser);
        TextView prntAdd = findViewById(R.id.prntAdd);
        TextView prntEmail = findViewById(R.id.prntEmail);
        TextView prntPhone = findViewById(R.id.prntPhone);
        Button btnConfirm = findViewById(R.id.btnConfirm);

        prntUser.setText(username);
        prntAdd.setText(address);
        prntEmail.setText(email);
        prntPhone.setText(phone);

        btnConfirm.setOnClickListener(v->{
            confirm.putExtra("username", username);
            confirm.putExtra("password", password);
            startActivity(confirm);
        });

    }
}