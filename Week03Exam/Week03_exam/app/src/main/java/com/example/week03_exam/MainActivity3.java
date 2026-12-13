package com.example.week03_exam;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity3 extends AppCompatActivity {

    EditText editCelsius;
    EditText editFahrenheit;

    Button btnToFahrenheit;
    Button btnToCelsius;

    TextView txtResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main3);

        editCelsius = findViewById(R.id.editCelsius);
        editFahrenheit = findViewById(R.id.editFahrenheit);

        btnToFahrenheit = findViewById(R.id.btnToFahrenheit);
        btnToCelsius = findViewById(R.id.btnToCelsius);

        txtResult = findViewById(R.id.txtResult);

        btnToFahrenheit.setOnClickListener(view -> {

            String input = editCelsius.getText().toString();

            if (input.isEmpty()) {

                Toast.makeText(
                        MainActivity3.this,
                        "섭씨 온도를 입력해주세요.",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            double celsius = Double.parseDouble(input);

            double fahrenheit = (celsius * 9 / 5) + 32;

            txtResult.setText(
                    String.format(
                            Locale.KOREA,
                            "섭씨 온도 %.2f도\n화씨 온도 %.2f도 입니다.",
                            celsius,
                            fahrenheit
                    )
            );

            Toast.makeText(
                    MainActivity3.this,
                    String.format(
                            Locale.KOREA,
                            "%.2f",
                            fahrenheit
                    ),
                    Toast.LENGTH_SHORT
            ).show();
        });


        btnToCelsius.setOnClickListener(view -> {

            String input = editFahrenheit.getText().toString();

            if (input.isEmpty()) {

                Toast.makeText(
                        MainActivity3.this,
                        "화씨 온도를 입력해주세요.",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            double fahrenheit = Double.parseDouble(input);

            double celsius = (fahrenheit - 32) * 5 / 9;

            txtResult.setText(
                    String.format(
                            Locale.KOREA,
                            "화씨 온도 %.2f도\n섭씨 온도 %.2f도 입니다.",
                            fahrenheit,
                            celsius
                    )
            );

            Toast.makeText(
                    MainActivity3.this,
                    String.format(
                            Locale.KOREA,
                            "%.2f",
                            celsius
                    ),
                    Toast.LENGTH_SHORT
            ).show();
        });
    }
}