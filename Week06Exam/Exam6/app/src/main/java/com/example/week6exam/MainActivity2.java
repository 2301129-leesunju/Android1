package com.example.week6exam;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Arrays;
import java.util.List;

public class MainActivity2 extends AppCompatActivity {

    RecyclerView recyclerView;
    List<String> countryList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        recyclerView = findViewById(R.id.recyclerView);

        countryList = Arrays.asList(
                "신라",
                "고구려",
                "백제",
                "발해",
                "옥저",
                "동예",
                "부여",
                "대한민국"
        );

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new CountryAdapter(countryList));
    }

    class CountryAdapter extends RecyclerView.Adapter<CountryAdapter.ViewHolder> {

        private final List<String> countries;

        CountryAdapter(List<String> countries) {
            this.countries = countries;
        }

        @Override
        public ViewHolder onCreateViewHolder(android.view.ViewGroup parent, int viewType) {

            TextView textView = new TextView(MainActivity2.this);

            RecyclerView.LayoutParams params =
                    new RecyclerView.LayoutParams(
                            RecyclerView.LayoutParams.MATCH_PARENT,
                            200
                    );

            textView.setLayoutParams(params);
            textView.setGravity(Gravity.CENTER_VERTICAL);
            textView.setPadding(16, 0, 16, 0);
            textView.setTextSize(12);
            textView.setTextColor(Color.DKGRAY);

            GradientDrawable background = new GradientDrawable();
            background.setColor(Color.WHITE);
            background.setStroke(1, Color.parseColor("#EEEEEE"));

            textView.setBackground(background);

            return new ViewHolder(textView);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {

            String country = countries.get(position);

            holder.textView.setText(country);

            holder.textView.setOnClickListener(v -> {
                Toast.makeText(
                        MainActivity2.this,
                        country + "에 대하여 알아보자",
                        Toast.LENGTH_SHORT
                ).show();
            });
        }

        @Override
        public int getItemCount() {
            return countries.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {

            TextView textView;

            ViewHolder(View itemView) {
                super(itemView);
                textView = (TextView) itemView;
            }
        }
    }
}