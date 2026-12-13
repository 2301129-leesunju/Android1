package com.example.week04exam;

import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity2 extends AppCompatActivity {

    private SeekBar seekWeight;
    private SeekBar seekHeight;

    private TextView tvWeight;
    private TextView tvHeight;
    private TextView tvResult;

    private static final double MIN_WEIGHT = 35.0;
    private static final double MAX_WEIGHT = 150.0;
    private static final double MIN_HEIGHT = 90.0;
    private static final double MAX_HEIGHT = 230.0;
    private static final double STEP = 0.5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        seekWeight = findViewById(R.id.seekWeight);
        seekHeight = findViewById(R.id.seekHeight);

        tvWeight = findViewById(R.id.tvWeight);
        tvHeight = findViewById(R.id.tvHeight);
        tvResult = findViewById(R.id.tvResult);

        tvWeight.setText("35.0 Kg");
        tvHeight.setText("90.0 Cm");

        seekWeight.setMax(230);

        seekWeight.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser) {

                        double weight =
                                MIN_WEIGHT + progress * STEP;

                        tvWeight.setText(
                                String.format(
                                        Locale.KOREA,
                                        "%.1f Kg",
                                        weight
                                )
                        );

                        calculateBMI();
                    }

                    @Override
                    public void onStartTrackingTouch(
                            SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(
                            SeekBar seekBar) {
                    }
                }
        );

        seekHeight.setMax(280);

        seekHeight.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser) {

                        double height =
                                MIN_HEIGHT + progress * STEP;

                        tvHeight.setText(
                                String.format(
                                        Locale.KOREA,
                                        "%.1f Cm",
                                        height
                                )
                        );

                        calculateBMI();
                    }

                    @Override
                    public void onStartTrackingTouch(
                            SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(
                            SeekBar seekBar) {
                    }
                }
        );
    }

    private void calculateBMI() {

        double weight =
                MIN_WEIGHT + seekWeight.getProgress() * STEP;

        double heightCm =
                MIN_HEIGHT + seekHeight.getProgress() * STEP;

        double heightM = heightCm / 100.0;

        double bmi =
                weight / (heightM * heightM);

        String result;

        if (bmi < 18.5) {
            result = "저체중";
        } else if (bmi < 23.0) {
            result = "정상 체중";
        } else if (bmi < 25.0) {
            result = "과체중";
        } else {
            result = "비만";
        }

        tvResult.setText(
                String.format(
                        Locale.KOREA,
                        "BMI : %.2f\n당신은 %s 입니다!",
                        bmi,
                        result
                )
        );
    }
}
