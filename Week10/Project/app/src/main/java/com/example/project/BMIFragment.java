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

public class BMIFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedState)
    {
        View view = inflater.inflate(R.layout.fragment_bmi, container, false);

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedState)
    {
        super.onViewCreated(view, savedState);

        EditText inputField1 = view.findViewById(R.id.editText11);
        EditText inputField2 = view.findViewById(R.id.editText12);
        TextView outputLabel = view.findViewById(R.id.textView1);
        Button actionButton = view.findViewById(R.id.button1);
        actionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                MyMethod method = new MyMethod(getActivity());
                method.bmi(inputField1, inputField2, outputLabel);
            }
        });
    }
}
