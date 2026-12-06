package com.example.nuorderingsystem;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class Reciept extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_reciept);

        TextView prntOrders = findViewById(R.id.prntOrders);
        TextView prntPrice = findViewById(R.id.prntPrice);
        TextView prntTotal = findViewById(R.id.prntTotal);

        String order = getIntent().getStringExtra("orders");
        String price = getIntent().getStringExtra("prices");
        String total = getIntent().getStringExtra("total");

        prntOrders.setText(order);
        prntPrice.setText(price);
        prntTotal.setText("TOTAL: $" + total);
    }
}