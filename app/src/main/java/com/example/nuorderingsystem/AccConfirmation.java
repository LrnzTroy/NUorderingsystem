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

public class AccConfirmation extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_acc_confirmation);

        Intent home = new Intent(AccConfirmation.this, MainActivity.class);

        TextView dispName = findViewById(R.id.dispName);
        TextView dispSummary = findViewById(R.id.dispSummary);
        Button btnHome = findViewById(R.id.btnHome);

        String username = getIntent().getStringExtra("username");
        String password = getIntent().getStringExtra("password");

        dispName.setText(username);
        dispSummary.setText("Your Account is Registered, "+ username);

        btnHome.setOnClickListener(v->{
            home.putExtra("username", username);
            home.putExtra("password", password);
            startActivity(home);
        });
    }
}