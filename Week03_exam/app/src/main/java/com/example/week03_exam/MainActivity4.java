package com.example.week03_exam;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
public class MainActivity4 extends AppCompatActivity {
    EditText editBirthYear;
    EditText editAge;
    Button btnCalculateAge;
    Button btnCalculateBirthYear;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main4);
        editBirthYear = findViewById(R.id.editBirthYear);
        editAge = findViewById(R.id.editAge);
        btnCalculateAge = findViewById(R.id.btnCalculateAge);
        btnCalculateBirthYear = findViewById(R.id.btnCalculateBirthYear);
        btnCalculateAge.setOnClickListener(view -> {
            String input = editBirthYear.getText().toString();
            if (input.isEmpty()) {
                Toast.makeText(
                        MainActivity4.this,
                        "출생년도를 입력해주세요.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }
            int birthYear = Integer.parseInt(input);
            int currentYear =
                    Calendar.getInstance().get(Calendar.YEAR);
            if (birthYear < 1 || birthYear > currentYear) {
                Toast.makeText(
                        MainActivity4.this,
                        "출생년도를 올바르게 입력해주세요.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }
            int age = currentYear - birthYear -1;
            Toast.makeText(
                    MainActivity4.this,
                    "당신의 나이는 " + age + "세입니다.",
                    Toast.LENGTH_SHORT
            ).show();
        });
        btnCalculateBirthYear.setOnClickListener(view -> {
            String input = editAge.getText().toString();
            if (input.isEmpty()) {
                Toast.makeText(
                        MainActivity4.this,
                        "나이를 입력해주세요.",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }
            int age = Integer.parseInt(input);
            if (age < 1 || age > 130) {
                Toast.makeText(
                        MainActivity4.this,
                        "나이는 1세에서 130세까지만 입력할 수 있습니다.",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }
            int currentYear =
                    Calendar.getInstance().get(Calendar.YEAR);
            int birthYear = currentYear - age -1;
            Toast.makeText(
                    MainActivity4.this,
                    "당신의 태어난 해는 "
                            + birthYear
                            + "년입니다.",
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}