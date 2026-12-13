package com.example.project;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;

public class CustomFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedState)
    {
        View view = inflater.inflate(R.layout.custom_fragment, container, false);

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedState)
    {
        super.onViewCreated(view, savedState);

        ViewPager pageViewer = view.findViewById(R.id.viewPager);
        FragmentManager manager = getChildFragmentManager();
        CustomViewAdapter adapter = new CustomViewAdapter(manager);
        pageViewer.setAdapter(adapter);
        pageViewer.setOffscreenPageLimit(2);

        TabLayout pageTabs = view.findViewById(R.id.tabLayout);
        pageTabs.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.background2));
        pageTabs.setTabTextColors(ContextCompat.getColor(requireContext(), R.color.unselected_text),
            ContextCompat.getColor(requireContext(), R.color.selected_text));
        pageTabs.setSelectedTabIndicatorColor(ContextCompat.getColor(requireContext(), R.color.indicator));
        pageTabs.setSelectedTabIndicatorHeight(10);
        pageTabs.setupWithViewPager(pageViewer);
    }
}
