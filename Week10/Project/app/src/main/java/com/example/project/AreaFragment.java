package com.example.project;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class AreaFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedState)
    {
        View view = inflater.inflate(R.layout.fragment_area, container, false);

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedState)
    {
        super.onViewCreated(view, savedState);

        EditText inputField = view.findViewById(R.id.editText2);
        TextView outputLabel = view.findViewById(R.id.textView2);
        Button actionButton1 = view.findViewById(R.id.button21);
        actionButton1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                MyMethod method = new MyMethod(getActivity());
                method.changeToPyung(inputField, outputLabel);

            }
        });

        Button actionButton2 = view.findViewById(R.id.button22);
        actionButton2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                MyMethod method = new MyMethod(getActivity());
                method.changeToMeter(inputField, outputLabel);
            }
        });
    }
}
