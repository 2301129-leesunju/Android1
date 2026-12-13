package com.example.week04exam;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity3 extends AppCompatActivity {

    private SeekBar seekCelsius;
    private SeekBar seekFahrenheit;

    private TextView tvCelsius;
    private TextView tvFahrenheit;
    private TextView tvResult;

    private RadioGroup radioGroup;
    private RadioButton radioCelsius;
    private RadioButton radioFahrenheit;

    private Button btnConvert;
    private Button btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        seekCelsius = findViewById(R.id.seekCelsius);
        seekFahrenheit = findViewById(R.id.seekFahrenheit);

        tvCelsius = findViewById(R.id.tvCelsius);
        tvFahrenheit = findViewById(R.id.tvFahrenheit);
        tvResult = findViewById(R.id.tvResult);

        radioGroup = findViewById(R.id.radioGroup);
        radioCelsius = findViewById(R.id.radioCelsius);
        radioFahrenheit = findViewById(R.id.radioFahrenheit);

        btnConvert = findViewById(R.id.btnConvert);
        btnReset = findViewById(R.id.btnReset);

        seekCelsius.setEnabled(true);
        seekFahrenheit.setEnabled(false);

        updateCelsius();
        updateFahrenheit();

        seekCelsius.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                double value = progress - 100;

                tvCelsius.setText(String.format(
                        Locale.KOREA,
                        "섭씨온도(%.1f°C)",
                        value
                ));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        seekFahrenheit.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                double value = progress - 100;

                tvFahrenheit.setText(String.format(
                        Locale.KOREA,
                        "화씨온도(%.1f°F)",
                        value
                ));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {

                if (checkedId == R.id.radioCelsius) {
                    seekCelsius.setEnabled(true);
                    seekFahrenheit.setEnabled(false);
                } else if (checkedId == R.id.radioFahrenheit) {
                    seekCelsius.setEnabled(false);
                    seekFahrenheit.setEnabled(true);
                }
            }
        });

        btnConvert.setOnClickListener(v -> {

            if (radioCelsius.isChecked()) {

                double celsius = seekCelsius.getProgress() - 100;
                double fahrenheit = (celsius * 1.8) + 32;

                tvResult.setText(String.format(
                        Locale.KOREA,
                        "섭씨온도 : %.1f°C, 화씨온도 : %.1f°F",
                        celsius,
                        fahrenheit
                ));

            } else {

                double fahrenheit = seekFahrenheit.getProgress() - 100;
                double celsius = (fahrenheit - 32) / 1.8;

                tvResult.setText(String.format(
                        Locale.KOREA,
                        "섭씨온도 : %.1f°C, 화씨온도 : %.1f°F",
                        celsius,
                        fahrenheit
                ));
            }
        });

        btnReset.setOnClickListener(v -> {

            seekCelsius.setProgress(100);
            seekFahrenheit.setProgress(132);

            radioCelsius.setChecked(true);

            seekCelsius.setEnabled(true);
            seekFahrenheit.setEnabled(false);

            tvResult.setText("");

            updateCelsius();
            updateFahrenheit();
        });
    }

    private void updateCelsius() {

        double value = seekCelsius.getProgress() - 100;

        tvCelsius.setText(String.format(
                Locale.KOREA,
                "섭씨온도(%.1f°C)",
                value
        ));
    }

    private void updateFahrenheit() {

        double value = seekFahrenheit.getProgress() - 100;

        tvFahrenheit.setText(String.format(
                Locale.KOREA,
                "화씨온도(%.1f°F)",
                value
        ));
    }
}
