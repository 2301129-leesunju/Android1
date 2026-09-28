package com.example.week03;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main3);
;
        LinearLayout layout1 = findViewById(R.id.layout1);
        LinearLayout layout1 = findViewById(R.id.layout2);

        EditText editText = findViewById(R.id.editText);
        TextView textView = findViewById(R.id.textView1);
        Button button1 = findViewById(R.id.button1);

        button1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = editText.getText().toString();
                if (name.isEmpty()){
                    Toast.makeText(getBaseContext(),"이름입니다.");

                }else {
                    textView.setText(name);
                    editText.setText("");
                }}}
        );





    };
    }