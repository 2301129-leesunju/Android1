package com.example.week03_exam;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;
public class MainActivity extends AppCompatActivity {

    EditText editRadius;
    Button btnCalculate;
    TextView txtRadius;
    TextView txtArea;
    LinearLayout resultLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        editRadius = findViewById(R.id.editRadius);
        btnCalculate = findViewById(R.id.btnCalculate);
        txtRadius = findViewById(R.id.txtRadius);
        txtArea = findViewById(R.id.txtArea);
        resultLayout = findViewById(R.id.resultlayout);

        btnCalculate.setOnClickListener(view -> {
            String input = editRadius.getText().toString();

            if (input.isEmpty()) {
                editRadius.setError("반지름을 입력하세요.");
                resultLayout.setVisibility(LinearLayout.GONE);
                return;
            }

            double radius = Double.parseDouble(input);

            double area = Math.PI * radius * radius;

            txtRadius.setText(
                    String.format(
                            Locale.KOREA,
                            "원의 반지름 : %.2f cm",
                            radius
                    )
            );

            txtArea.setText(
                    String.format(
                            Locale.KOREA,
                            "원의 면적 : %,.2f cm²",
                            area
                    )
            );

            resultLayout.setVisibility(LinearLayout.VISIBLE);
        });
    }
}