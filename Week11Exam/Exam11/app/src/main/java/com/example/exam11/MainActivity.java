package com.example.exam11;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button report1 = findViewById(R.id.btnReport1);
        Button report2 = findViewById(R.id.btnReport2);
        Button report3 = findViewById(R.id.btnReport3);

        report1.setOnClickListener(v ->
                startActivity(new Intent(this, SenderActivity.class)));

        report2.setOnClickListener(v ->
                startActivity(new Intent(this, BatteryActivity.class)));

        report3.setOnClickListener(v ->
                startActivity(new Intent(this, DeviceActivity.class)));
    }
}