package com.example.week5exam;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.EditText;
import android.app.AlertDialog;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {

    private EditText gradeEditText;

    private final String[] grades = {
            "1학년", "2학년", "3학년", "4학년"
    };

    private int selectedGrade = -1;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        gradeEditText = findViewById(R.id.gradeEditText);

        // 입력란을 누르면 학년 선택 다이얼로그 표시
        gradeEditText.setOnClickListener(v -> showGradeDialog());

        // 키보드 입력 대신 선택 창을 사용
        gradeEditText.setFocusable(false);
        gradeEditText.setClickable(true);
    }

    private void showGradeDialog() {

        // 현재 입력된 학년이 있으면 해당 항목을 선택 상태로 설정
        int checkedItem = selectedGrade;

        new AlertDialog.Builder(this)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .setTitle("몇학년 입니까?")
                .setSingleChoiceItems(
                        grades,
                        checkedItem,
                        (dialog, which) -> {
                            selectedGrade = which;
                        }
                )
                .setPositiveButton("닫기", (dialog, which) -> {
                    // 선택한 학년을 입력란에 표시
                    if (selectedGrade >= 0) {
                        gradeEditText.setText(grades[selectedGrade]);
                    }
                    dialog.dismiss();
                })
                .show();
    }
}
