 package com.example.nuorderingsystem;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        EditText logUn = findViewById(R.id.logUn);
        EditText logPw = findViewById(R.id.logPw);
        Button btnLog = findViewById(R.id.btnLog);

        btnLog.setOnClickListener(v->{
            String logUser = "User123";
            String logPass = "Password123";
            String user = logUn.getText().toString().trim();
            String pass = logPw.getText().toString().trim();

            if (user.isEmpty()){
                Toast.makeText(this, "Enter Username", Toast.LENGTH_SHORT).show();
            } else if (pass.isEmpty()) {
                Toast.makeText(this, "Enter Password", Toast.LENGTH_SHORT).show();
            } else if (user.equals(logUser) && pass.equals(logPass)){
                Toast.makeText(this, "You have successfully logged in, welcome!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Incorrect Username or Password.", Toast.LENGTH_SHORT).show();
            }
            return;
        });
    }
}