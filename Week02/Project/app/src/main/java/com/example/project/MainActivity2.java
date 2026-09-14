package com.example.project;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        Animation anim = new AlphaAnimation(0.0f,1.0f);
        anim.setDuration(100);
        anim.setStartOffset(20);
        anim.setRepeatMode(Animation.REVERSE);
        anim.setRepeatCount(Animation.INFINITE);

        TextView textView1 = findViewById(R.id.textView1);
        textView1.startAnimation(anim);
        textView1.setSelected(true);

        TextView textView2 = findViewById(R.id.textView2);
//        textView2.startAnimation(anim);
        textView2.setTextColor(Color.RED);
        final int[] count = new int[1];
        Button button = findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                count[0]++;
                if (count[0] ==1){
                    Toast.makeText(getBaseContext(),
                            "버튼을 눌렀습니다.",
                            Toast.LENGTH_LONG).show();
                } else if (count[0] ==2){
                    Snackbar.make(view,
                            "스낵바 실행중!!!",Toast.LENGTH_LONG).setDuration(2500).show();
                    count[0]=0;
                }
            }
        });
        };
    }
