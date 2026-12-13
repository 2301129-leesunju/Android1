package com.example.project;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    private int progress = 0;
    private final int MAX = 100;
    private final int MIN = 0;
    private TextView outputLabel1, outputLabel2, outputLabel3;
    private ProgressBar progressIndicator1, progressIndicator2, progressIndicator3;

    @Override
    protected void onCreate(Bundle savedState)
    {
        super.onCreate(savedState);
        setContentView(R.layout.activity_main2);

        outputLabel1 = findViewById(R.id.textView1);
        progressIndicator1 = findViewById(R.id.progress1);
        outputLabel2 = findViewById(R.id.textView2);
        progressIndicator2 = findViewById(R.id.progress2);
        outputLabel3 = findViewById(R.id.textView3);
        progressIndicator3 = findViewById(R.id.progress3);
        print();

        Button actionButton1 = findViewById(R.id.button1);
        actionButton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                progress += 10;
                if (progress >= MAX)
                    progress = MAX;
                print();
            }
        });

        Button actionButton2 = findViewById(R.id.button2);
        actionButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                progress -= 10;
                if (progress <= MIN)
                    progress = MIN;
                print();
            }
        });
    }

    private void print()

    {
        outputLabel1.setText(String.format("%d %%", progress));
        progressIndicator1.setProgress(progress);
        outputLabel2.setText(String.format("%d %%", progress));
        progressIndicator2.setProgress(progress);
        outputLabel3.setText(String.format("%d %%", progress));
        progressIndicator3.setProgress(progress);
    }
}
