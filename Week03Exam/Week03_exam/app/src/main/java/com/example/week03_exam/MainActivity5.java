package com.example.week03_exam;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
public class MainActivity5 extends AppCompatActivity {
    CheckBox checkReading;
    CheckBox checkTravel;
    CheckBox checkGame;
    Button btnSelect;
    TextView txtResult;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main5);
        checkReading = findViewById(R.id.checkReading);
        checkTravel = findViewById(R.id.checkTravel);
        checkGame = findViewById(R.id.checkGame);
        btnSelect = findViewById(R.id.btnSelect);
        txtResult = findViewById(R.id.txtResult);
        btnSelect.setOnClickListener(view -> {
            String result = "";
            if (checkReading.isChecked()) {
                result += "독서";
            }
            if (checkTravel.isChecked()) {
                if (!result.isEmpty()) {
                    result += ", ";
                }
                result += "여행";
            }
            if (checkGame.isChecked()) {
                if (!result.isEmpty()) {
                    result += ", ";
                }
                result += "게임";
            }
            if (result.isEmpty()) {
                Toast.makeText(
                        MainActivity5.this,
                        "취미를 선택해주세요.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }
            String message = "선택한 취미 : " + result;
            txtResult.setText(message);
            Toast.makeText(
                    MainActivity5.this,
                    message,
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}