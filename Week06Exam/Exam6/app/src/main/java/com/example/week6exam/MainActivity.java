package com.example.week6exam;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    Button btnInput;
    Button btnResult;

    ArrayList<String> fruitList;
    ArrayList<Boolean> checkedList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        btnInput = findViewById(R.id.btnInput);
        btnResult = findViewById(R.id.btnResult);

        fruitList = new ArrayList<>(Arrays.asList(
                "사과",
                "배",
                "귤",
                "바나나",
                "복숭아",
                "수박"
        ));

        checkedList = new ArrayList<>();

        for (int i = 0; i < fruitList.size(); i++) {
            checkedList.add(false);
        }

        setFruitList();

        btnInput.setOnClickListener(v -> showInputDialog());

        btnResult.setOnClickListener(v -> showResultDialog());
    }

    private void setFruitList() {
        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);

        for (int i = 0; i < fruitList.size(); i++) {
            final int position = i;

            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(12, 0, 8, 0);

            TextView textView = new TextView(this);
            textView.setText(fruitList.get(i));
            textView.setTextSize(14);
            textView.setTextColor(Color.DKGRAY);
            textView.setGravity(Gravity.CENTER_VERTICAL);

            LinearLayout.LayoutParams textParams =
                    new LinearLayout.LayoutParams(0, 48, 1);

            row.addView(textView, textParams);

            CheckBox checkBox = new CheckBox(this);
            checkBox.setChecked(checkedList.get(i));

            checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                checkedList.set(position, isChecked);
            });

            row.addView(checkBox);

            container.addView(row);
        }

        ArrayList<LinearLayout> rows = new ArrayList<>();

        for (int i = 0; i < container.getChildCount(); i++) {
            View view = container.getChildAt(i);
            if (view instanceof LinearLayout) {
                rows.add((LinearLayout) view);
            }
        }

        listView.setAdapter(new android.widget.BaseAdapter() {
            @Override
            public int getCount() {
                return fruitList.size();
            }

            @Override
            public Object getItem(int position) {
                return fruitList.get(position);
            }

            @Override
            public long getItemId(int position) {
                return position;
            }

            @Override
            public View getView(int position, View convertView, android.view.ViewGroup parent) {
                LinearLayout row = new LinearLayout(MainActivity.this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setGravity(Gravity.CENTER_VERTICAL);
                row.setPadding(12, 0, 8, 0);

                TextView textView = new TextView(MainActivity.this);
                textView.setText(fruitList.get(position));
                textView.setTextSize(14);
                textView.setTextColor(Color.DKGRAY);
                textView.setGravity(Gravity.CENTER_VERTICAL);

                LinearLayout.LayoutParams textParams =
                        new LinearLayout.LayoutParams(0, 48, 1);

                row.addView(textView, textParams);

                CheckBox checkBox = new CheckBox(MainActivity.this);
                checkBox.setChecked(checkedList.get(position));

                checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                    checkedList.set(position, isChecked);
                });

                row.addView(checkBox);

                return row;
            }
        });
    }

    private void showInputDialog() {
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);

        TextView titleText = new TextView(this);
        titleText.setText("과일 이름 :");
        titleText.setTextSize(16);
        titleText.setTextColor(Color.DKGRAY);
        titleText.setPadding(16, 14, 16, 5);

        EditText editText = new EditText(this);
        editText.setHint("과일 이름 입력해주세요");
        editText.setTextSize(14);
        editText.setPadding(16, 0, 16, 10);

        layout.addView(titleText);
        layout.addView(editText);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("과일 입력")
                .setView(layout)
                .setPositiveButton("확인", null)
                .create();

        dialog.setOnShowListener(d -> {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
                String fruitName = editText.getText().toString().trim();

                if (fruitName.isEmpty()) {
                    Toast.makeText(this, "과일 이름을 입력해주세요", Toast.LENGTH_SHORT).show();
                    return;
                }

                fruitList.add(fruitName);
                checkedList.add(false);

                setFruitList();

                Toast.makeText(this, "입력되었습니다", Toast.LENGTH_SHORT).show();

                dialog.dismiss();
            });
        });

        dialog.show();
    }

    private void showResultDialog() {
        ArrayList<String> selectedFruits = new ArrayList<>();

        for (int i = 0; i < fruitList.size(); i++) {
            if (checkedList.get(i)) {
                selectedFruits.add(fruitList.get(i));
            }
        }

        if (selectedFruits.isEmpty()) {
            Toast.makeText(this, "과일을 선택해주세요", Toast.LENGTH_SHORT).show();
            return;
        }

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(16, 0, 16, 0);

        for (String fruit : selectedFruits) {
            TextView textView = new TextView(this);
            textView.setText(fruit);
            textView.setTextSize(15);
            textView.setTextColor(Color.DKGRAY);
            textView.setPadding(0, 8, 0, 8);
            layout.addView(textView);
        }

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("선택한 과일 목록")
                .setView(layout)
                .setNegativeButton("삭제", null)
                .setPositiveButton("확인", null)
                .create();

        dialog.setOnShowListener(d -> {
            dialog.getButton(AlertDialog.BUTTON_NEGATIVE).setOnClickListener(v -> {
                int deleteCount = 0;

                for (int i = fruitList.size() - 1; i >= 0; i--) {
                    if (checkedList.get(i)) {
                        fruitList.remove(i);
                        checkedList.remove(i);
                        deleteCount++;
                    }
                }

                setFruitList();

                dialog.dismiss();

                Toast.makeText(
                        this,
                        deleteCount + "개 삭제했습니다",
                        Toast.LENGTH_SHORT
                ).show();
            });
        });

        dialog.show();
    }
}