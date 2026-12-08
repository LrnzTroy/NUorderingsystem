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

public class OrderMenu extends AppCompatActivity {

    double total;
    String orders = "", price = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_order_menu);

        Intent orderSummary = new Intent(OrderMenu.this, Reciept.class);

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
            orders = orders + "Elden Ring\n";
            price = price + "59.99\n";
        });
        btnDS.setOnClickListener(v-> {
            total += 39.99;
            orders = orders + "Dark Souls 1\n";
            price = price + "39.99\n";
        });
        btnDbl.setOnClickListener(v-> {
            total += 49.99;
            orders = orders + "Diablo IV\n";
            price = price + "$49.99\n";
        });
        btnTkk.setOnClickListener(v-> {
            total += 39.99;
            orders = orders + "Tekken 8\n";
            price = price + "$39.99\n";
        });
        viewOrder.setOnClickListener(v-> {
            String totalPrnt = String.valueOf(total);
            orderSummary.putExtra("orders", orders);
            orderSummary.putExtra("prices", price);
            orderSummary.putExtra("total", totalPrnt);
            startActivity(orderSummary);
        });

    }
}