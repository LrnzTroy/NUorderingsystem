package com.example.nuorderingsystem;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class OrderMenu extends AppCompatActivity {

    double total;
    String orders, price;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_order_menu);

        TextView txtWelcome = findViewById(R.id.txtWelcome);
        String user = getIntent().getStringExtra("username");
        txtWelcome.setText("Welcome, " + user + "!");

        Button btnER = findViewById(R.id.btnER);
        Button btnDS = findViewById(R.id.btnDS);
        Button btnDbl = findViewById(R.id.btnDbl);
        Button btnTkk = findViewById(R.id.btnTkk);
        Button viewOrder = findViewById(R.id.viewOrder);



        btnER.setOnClickListener(v-> {
            total += 59.99;
            orders = orders + "\n" + "Elden Ring";
            price = price + "\n" + "$59.99";
        });
        btnDS.setOnClickListener(v-> {
            total += 39.99;
            orders = orders + "\n" + "Dark Souls 1";
            price = price + "\n" + "39.99";
        });
        btnDbl.setOnClickListener(v-> {
            total += 49.99;
            orders = orders + "\n" + "Diablo IV";
            price = price + "\n" + "$49.99";
        });
        btnTkk.setOnClickListener(v-> {
            total += 39.99;
            orders = orders + "\n" + "Tekken 8";
            price = price + "\n" + "$39.99";
        });
        viewOrder.setOnClickListener(v-> {

        });

    }
}