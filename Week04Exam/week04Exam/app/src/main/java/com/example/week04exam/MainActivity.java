package com.example.week04exam;

import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private SeekBar seekNumber1;
    private SeekBar seekNumber2;

    private TextView tvNumber1;
    private TextView tvNumber2;
    private TextView tvResult;
    private TextView tvResultTitle;
    private Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        seekNumber1 = findViewById(R.id.seekNumber1);
        seekNumber2 = findViewById(R.id.seekNumber2);

        tvNumber1 = findViewById(R.id.tvNumber1);
        tvNumber2 = findViewById(R.id.tvNumber2);

        tvResult = findViewById(R.id.tvResult);
        tvResultTitle = findViewById(R.id.tvResultTitle);

        btnCalculate = findViewById(R.id.btnCalculate);

        updateNumberLabels();

        SeekBar.OnSeekBarChangeListener listener =
                new SeekBar.OnSeekBarChangeListener() {

                    @Override
                    public void onProgressChanged(
                            SeekBar seekBar,
                            int progress,
                            boolean fromUser) {

                        updateNumberLabels();

                        if (fromUser) {
                            tvResult.setText("");
                        }
                    }

                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {
                    }

                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {
                    }
                };

        seekNumber1.setOnSeekBarChangeListener(listener);
        seekNumber2.setOnSeekBarChangeListener(listener);

        btnCalculate.setOnClickListener(v -> {

            tvResultTitle.setVisibility(TextView.GONE);

            int a = seekNumber1.getProgress() + 1;
            int b = seekNumber2.getProgress() + 1;

            int gcd = gcd(a, b);

            int lcm = (a / gcd) * b;

            tvResult.setText(
                    a + ", " + b + "의 최대공약수는 "
                            + gcd + "입니다.\n"
                            + a + ", " + b + "의 최소공배수는 "
                            + lcm + "입니다."
            );
        });
    }

    private void updateNumberLabels() {

        int number1 = seekNumber1.getProgress() + 1;
        int number2 = seekNumber2.getProgress() + 1;

        tvNumber1.setText("자연수 입력(" + number1 + ")");
        tvNumber2.setText("자연수 입력(" + number2 + ")");
    }

    private int gcd(int a, int b) {

        while (b != 0) {

            int temp = a % b;

            a = b;
            b = temp;
        }

        return a;
    }
}