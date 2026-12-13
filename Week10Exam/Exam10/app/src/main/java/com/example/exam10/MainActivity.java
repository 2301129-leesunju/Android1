
package com.example.exam10;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    LinearLayout first, second;
    Button btnToggle;
    ViewPager2 viewPager2, viewPager;
    TabLayout tabLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        first = findViewById(R.id.first);
        second = findViewById(R.id.second);
        btnToggle = findViewById(R.id.btnToggle);
        viewPager2 = findViewById(R.id.viewPager2);
        viewPager = findViewById(R.id.viewPager);
        tabLayout = findViewById(R.id.tabLayout);

        ArrayList<String> contents = new ArrayList<>();

        for (int i = 1; i <= 6; i++) {
            contents.add(i + " Page");
        }

        viewPager2.setAdapter(new PageAdapter(contents));

        viewPager2.setOrientation(
                ViewPager2.ORIENTATION_VERTICAL
        );

        btnToggle.setOnClickListener(v -> {

            if (viewPager2.getOrientation()
                    == ViewPager2.ORIENTATION_VERTICAL) {

                viewPager2.setOrientation(
                        ViewPager2.ORIENTATION_HORIZONTAL
                );

                btnToggle.setText("세로로 슬라이드");

            } else {

                viewPager2.setOrientation(
                        ViewPager2.ORIENTATION_VERTICAL
                );

                btnToggle.setText("가로로 슬라이드");
            }
        });

        viewPager.setAdapter(new TabAdapter(this));

        String[] names = {
                "HOME", "CHATTING", "NEWS", "SETTING"
        };

        int[] icons = {
                android.R.drawable.ic_menu_myplaces,
                android.R.drawable.ic_dialog_email,
                android.R.drawable.ic_menu_view,
                android.R.drawable.ic_menu_preferences
        };

        new TabLayoutMediator(
                tabLayout,
                viewPager,
                (tab, position) -> {
                    tab.setText(names[position]);
                    tab.setIcon(icons[position]);
                }
        ).attach();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        menu.add(0, 1, 0, "새로운 슬라이드")
                .setCheckable(true)
                .setChecked(false)
                .setShowAsAction(MenuItem.SHOW_AS_ACTION_NEVER);

        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == 1) {

            item.setChecked(!item.isChecked());

            if (item.isChecked()) {
                first.setVisibility(View.GONE);
                second.setVisibility(View.VISIBLE);
            } else {
                first.setVisibility(View.VISIBLE);
                second.setVisibility(View.GONE);
            }

            return true;
        }

        return super.onOptionsItemSelected(item);
    }


    class PageAdapter extends RecyclerView.Adapter<PageAdapter.Holder> {

        ArrayList<String> contents;

        int[] colors = {
                0xFFAB62C7,
                0xFF8BC34A,
                0xFFFF9800,
                0xFF2196F3,
                0xFFE91E63,
                0xFF009688
        };

        PageAdapter(ArrayList<String> contents) {
            this.contents = contents;
        }

        @NonNull
        @Override
        public Holder onCreateViewHolder(
                @NonNull android.view.ViewGroup parent,
                int viewType) {

            TextView text = new TextView(parent.getContext());

            text.setLayoutParams(
                    new ViewGroup.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.MATCH_PARENT
                    )
            );

            text.setGravity(Gravity.CENTER);
            text.setTextSize(32);
            text.setTextColor(Color.WHITE);

            return new Holder(text);
        }

        @Override
        public void onBindViewHolder(
                @NonNull Holder holder, int position) {

            holder.text.setText(contents.get(position));
            holder.text.setBackgroundColor(colors[position]);
        }

        @Override
        public int getItemCount() {
            return contents.size();
        }

        class Holder extends RecyclerView.ViewHolder {

            TextView text;

            Holder(View view) {
                super(view);
                text = (TextView) view;
            }
        }
    }


    class TabAdapter extends FragmentStateAdapter {

        TabAdapter(AppCompatActivity activity) {
            super(activity);
        }

        @NonNull
        @Override
        public Fragment createFragment(int position) {
            return TabFragment.newInstance(position);
        }

        @Override
        public int getItemCount() {
            return 4;
        }
    }

    public static class TabFragment extends Fragment {

        public static TabFragment newInstance(int position) {

            TabFragment fragment = new TabFragment();

            Bundle bundle = new Bundle();
            bundle.putInt("position", position);

            fragment.setArguments(bundle);

            return fragment;
        }

        @Override
        public View onCreateView(
                @NonNull android.view.LayoutInflater inflater,
                android.view.ViewGroup container,
                Bundle savedInstanceState) {

            int position = getArguments().getInt("position");

            FrameLayout layout = new FrameLayout(requireContext());

            int[] colors = {
                    0xFF8BC34A,
                    0xFFFFBBA0,
                    0xFF2196F3,
                    0xFF2196F3
            };

            layout.setBackgroundColor(colors[position]);

            if (position == 3) {
                RecyclerView recyclerView = new RecyclerView(requireContext());
                recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

                ArrayList<String> names = new ArrayList<>();
                names.add("홍길동");
                names.add("이대한");
                names.add("한민국");
                names.add("이윤지");

                recyclerView.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>() {
                    @NonNull
                    @Override
                    public RecyclerView.ViewHolder onCreateViewHolder(
                            @NonNull ViewGroup parent, int viewType) {

                        TextView textView = new TextView(requireContext());

                        RecyclerView.LayoutParams params = new RecyclerView.LayoutParams(
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                ViewGroup.LayoutParams.WRAP_CONTENT
                        );

                        params.setMargins(20, 10, 20, 10);

                        textView.setLayoutParams(params);
                        textView.setTextSize(20);
                        textView.setTextColor(Color.WHITE);
                        textView.setGravity(Gravity.CENTER);
                        textView.setPadding(30, 25, 30, 25);
                        textView.setBackgroundColor(0xFF1976D2);
                        textView.setClickable(true);
                        textView.setFocusable(true);
                        textView.setElevation(4);

                        return new RecyclerView.ViewHolder(textView) {};
                    }

                    @Override
                    public void onBindViewHolder(
                            @NonNull RecyclerView.ViewHolder holder, int position) {

                        TextView textView = (TextView) holder.itemView;
                        textView.setText(names.get(position));

                        textView.setOnClickListener(v -> {
                            Toast.makeText(
                                    requireContext(),
                                    names.get(position),
                                    Toast.LENGTH_SHORT
                            ).show();
                        });
                    }

                    @Override
                    public int getItemCount() {
                        return names.size();
                    }
                });

                layout.addView(recyclerView);
            } else {

                Button button = new Button(requireContext());

                String[] names = {
                        "첫번째 TAB",
                        "두번째 TAB",
                        "세번째 TAB"
                };

                button.setText(names[position]);

                FrameLayout.LayoutParams params =
                        new FrameLayout.LayoutParams(
                                -2, -2, Gravity.CENTER
                        );

                layout.addView(button, params);
            }

            return layout;
        }
    }
}
