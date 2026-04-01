package com.example.afinal.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.afinal.DatabaseManager;
import com.example.afinal.R;

public class LoginActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin, btnRegister;

    DatabaseManager dbManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        dbManager = new DatabaseManager(this);

        etUsername = findViewById(R.id.et_username);
        etPassword = findViewById(R.id.et_password);
        btnLogin = findViewById(R.id.btn_login);
        btnRegister = findViewById(R.id.btn_go_register);

        btnLogin.setOnClickListener(v -> {

            String username = etUsername.getText().toString();
            String password = etPassword.getText().toString();

            boolean success = dbManager.loginUser(username, password);

            if (success) {

                Intent intent = new Intent(this, MainActivity.class);
                startActivity(intent);
                finish();

            } else {

                Toast.makeText(this, "Login failed", Toast.LENGTH_SHORT).show();

            }

        });

        btnRegister.setOnClickListener(v -> {

            Intent intent = new Intent(this, RegisterActivity.class);
            startActivity(intent);

        });
    }
}