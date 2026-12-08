package com.example.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import kotlin.TuplesKt;

public class Registration extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_registration);

        EditText userReg = findViewById(R.id.userReg);
        EditText addReg = findViewById(R.id.addReg);
        EditText emailReg = findViewById(R.id.emailReg);
        EditText phoneReg = findViewById(R.id.phoneReg);
        EditText passReg = findViewById(R.id.passReg);
        EditText cPassReg = findViewById(R.id.cPassReg);
        Button btnReg = findViewById(R.id.btnReg);

        Bundle accInfo = new Bundle();
        Intent register = new Intent(Registration.this, RegProfile.class);

        btnReg.setOnClickListener(v-> {
            String user = userReg.getText().toString().trim();
            String address = addReg.getText().toString().trim();
            String email = emailReg.getText().toString().trim();
            String phone = phoneReg.getText().toString().trim();
            String password = passReg.getText().toString().trim();
            String cPass = cPassReg.getText().toString().trim();

            if(user.isEmpty() || address.isEmpty() || email.isEmpty() || phone.isEmpty() || !password.equals(cPass)){
                Toast.makeText(this, "Please Enter Valid Information", Toast.LENGTH_SHORT).show();
            }else if(password.equals(cPass)) {
                accInfo.putString("username", user);
                accInfo.putString("address", address);
                accInfo.putString("email", email);
                accInfo.putString("phone", phone);
                accInfo.putString("password", password);

                register.putExtras(accInfo);

                startActivity(register);
            }
        });
    }
}