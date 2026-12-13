package com.example.project;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedState)
    {
        super.onCreate(savedState);
        setContentView(R.layout.activity_login);

        Intent intent = getIntent();
        String id = intent.getStringExtra("id");
        TextView outputLabel = findViewById(R.id.textView);
        outputLabel.setText("안녕하세요 " + id  + "님");

        SharedPreferences preferences = getSharedPreferences(MainActivity.FILENAME, MODE_PRIVATE);
        String color = preferences.getString("color", "#FFFFFF");
        View root = findViewById(android.R.id.content);
        root.setBackgroundColor(Color.parseColor(color));

    }
}
