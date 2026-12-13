package com.example.week5exam;

import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        Button btnAlertDialog = findViewById(R.id.btnAlertDialog);
        Button btnInputDialog = findViewById(R.id.btnInputDialog);
        Button btnListDialog = findViewById(R.id.btnListDialog);

        btnAlertDialog.setOnClickListener(v -> showAlertDialog());
        btnInputDialog.setOnClickListener(v -> showInputDialog());
        btnListDialog.setOnClickListener(v -> showListDialog());
    }

    private void showAlertDialog() {
        new AlertDialog.Builder(this)
                .setTitle("알림")
                .setMessage("이번주 레포트는 Dialog 입니다")
                .setPositiveButton("확인", (dialog, which) ->
                        Toast.makeText(
                                MainActivity2.this,
                                "확인하였습니다",
                                Toast.LENGTH_SHORT
                        ).show()
                )
                .show();
    }

    private void showInputDialog() {
        EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setHint("이름 입력");
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        input.setPadding(24, 16, 24, 16);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 8, 24, 0);
        layout.addView(input);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("이름 입력")
                .setView(layout)
                .setNegativeButton("CANCEL", (d, which) -> d.dismiss())
                .setPositiveButton("OK", null)
                .create();

        dialog.setOnShowListener(d -> {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                    .setOnClickListener(v -> {
                        String name = input.getText().toString().trim();

                        if (name.isEmpty()) {
                            Toast.makeText(
                                    MainActivity2.this,
                                    "입력해주세요",
                                    Toast.LENGTH_SHORT
                            ).show();
                        } else {
                            Toast.makeText(
                                    MainActivity2.this,
                                    name,
                                    Toast.LENGTH_SHORT
                            ).show();
                            dialog.dismiss();
                        }
                    });
        });

        dialog.show();
    }



    private void showListDialog() {
        String[] hobbies = {
                "독서", "등산", "수영", "수집", "영화"
        };

        boolean[] checkedItems = new boolean[hobbies.length];

        new AlertDialog.Builder(this)
                .setTitle("당신의 취미는?")
                .setMultiChoiceItems(
                        hobbies,
                        checkedItems,
                        (dialog, which, isChecked) -> {
                            if (isChecked) {
                                int count = 0;

                                for (boolean checked : checkedItems) {
                                    if (checked) {
                                        count++;
                                    }
                                }

                                if (count > 2) {
                                    checkedItems[which] = false;

                                    android.widget.ListView listView =
                                            ((AlertDialog) dialog).getListView();

                                    listView.setItemChecked(which, false);

                                    Toast.makeText(
                                            MainActivity2.this,
                                            "취미는 최대 2개까지 선택할 수 있습니다",
                                            Toast.LENGTH_SHORT
                                    ).show();
                                } else {
                                    checkedItems[which] = true;
                                }
                            } else {
                                checkedItems[which] = false;
                            }
                        }
                )
                .setPositiveButton("닫기", (dialog, which) -> {
                    StringBuilder selectedHobbies = new StringBuilder();

                    for (int i = 0; i < hobbies.length; i++) {
                        if (checkedItems[i]) {
                            if (selectedHobbies.length() > 0) {
                                selectedHobbies.append(", ");
                            }

                            selectedHobbies.append(hobbies[i]);
                        }
                    }

                    String message = selectedHobbies.length() > 0
                            ? "취미 : " + selectedHobbies
                            : "취미를 선택해주세요";

                    Toast.makeText(
                            MainActivity2.this,
                            message,
                            Toast.LENGTH_SHORT
                    ).show();
                })
                .show();
    }


}
