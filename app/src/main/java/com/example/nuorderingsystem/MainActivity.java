package com.example.nuorderingsystem;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editTextText, edtPassword;
    CheckBox checkBox;
    Button btnLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect XML components
        editTextText = findViewById(R.id.editTextText);
        edtPassword = findViewById(R.id.edtPassword);
        checkBox = findViewById(R.id.checkBox);
        btnLogin = findViewById(R.id.btnLogin);

        // Login Button
        btnLogin.setOnClickListener(v -> {

            String username = editTextText.getText().toString().trim();
            String password = edtPassword.getText().toString().trim();

            if (username.isEmpty()) {
                editTextText.setError("Please enter your username");
            }
            else if (password.isEmpty()) {
                edtPassword.setError("Please enter your password");
            }
            else {
                if (checkBox.isChecked()) {
                    Toast.makeText(MainActivity.this,
                            "Remember Me is enabled",
                            Toast.LENGTH_SHORT).show();
                }

                Toast.makeText(MainActivity.this,
                        "Login Successful!",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}