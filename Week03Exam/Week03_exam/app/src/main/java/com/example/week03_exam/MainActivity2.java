package com.example.week03_exam;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;
public class MainActivity2 extends AppCompatActivity {
    EditText editId;
    EditText editPassword;
    Button btnLogin;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        editId = findViewById(R.id.editId);
        editPassword = findViewById(R.id.editPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnLogin.setOnClickListener(view -> {
            String id = editId.getText().toString();
            String password = editPassword.getText().toString();
            if (id.isEmpty() || password.isEmpty()) {
                Toast.makeText(
                        MainActivity2.this,
                        "데이터 입력 해주세요",
                        Toast.LENGTH_SHORT
                ).show();
            } else {
                Snackbar.make(
                        view,
                        "아이디 : " + id + " 비밀번호 : " + password,
                        Snackbar.LENGTH_LONG
                ).show();
            }
        });
    }
}