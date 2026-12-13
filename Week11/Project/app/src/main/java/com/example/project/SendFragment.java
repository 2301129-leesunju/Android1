package com.example.project;

import static android.widget.Toast.LENGTH_SHORT;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

public class SendFragment extends Fragment implements View.OnClickListener {
    private EditText inputField;
    private TextView outputLabel;
    private  boolean receiver1 = false, receiver2 = false;

    private final BroadcastReceiver receiver = new BroadcastReceiver()

    {
        @Override
        public void onReceive(Context context, Intent intent)
        {
            String action = intent.getAction();
            String message = intent.getStringExtra("message");
            if (action != null) {
                switch (action) {
                    case CustomConst.CUSTOM1:
                        receiver1 = true;
                        outputLabel.setText(receiver2 ? "수신 1과 2 모두에게 송신 : " :
                                "수신 1에게만 송신 : " + message);
                        break;
                    case CustomConst.CUSTOM2:
                        receiver2 = true;
                        outputLabel.setText(receiver1 ? "수신 1과 2 모두에게 송신 : " :
                                "수신 2에게만 송신 : " + message);
                        break;
                }
            }
        }
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedState)
    {
        View view = inflater.inflate(R.layout.send_fragment, container, false);

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedState)
    {
        super.onViewCreated(view, savedState);
        inputField = view.findViewById(R.id.editText);
        outputLabel = view.findViewById(R.id.textView);

        Button actionButton1 = view.findViewById(R.id.button1);
        actionButton1.setOnClickListener(this);
        Button actionButton2 = view.findViewById(R.id.button2);
        actionButton2.setOnClickListener(this);
        Button actionButton3 = view.findViewById(R.id.button3);
        actionButton3.setOnClickListener(this);
        Button actionButton4 = view.findViewById(R.id.button4);
        actionButton4.setOnClickListener(this);
    }

    @Override
    public void onStart()
    {
        super.onStart();
        IntentFilter filter = new IntentFilter();
        filter.addAction(CustomConst.CUSTOM1);
        filter.addAction(CustomConst.CUSTOM2);
        ContextCompat.registerReceiver(requireContext(), receiver, filter, ContextCompat.RECEIVER_NOT_EXPORTED);
    }

    @Override
    public void onStop()
    {
        super.onStop();
        requireContext().unregisterReceiver(receiver);
        Local
    }

    @Override
    public void onClick(View v)
    {
        int id = v.getId();
        if (id == R.id.button1) {
            sendCustom(CustomConst.CUSTOM1);
        } else if (id == R.id.button2) {
            sendCustom(CustomConst.CUSTOM2);
        } else if (id == R.id.button3) {
            sendCustom(CustomConst.CUSTOM1, CustomConst.CUSTOM2);
        } else {
           localSend();
        }
    }

    private void localSend()

    {
        String message = inputField.getText().toString();
        if (message.isEmpty()) {
            Toast.makeText(getContext(), "방송 내용 입력", LENGTH_SHORT).show();
        } else {
            inputField.setText("");
            Intent intent = new Intent(CustomConst.LOCAL);
            intent.putExtra("message", message);
            LLocalBroadcastManager

        }
    }

    private void sendCustom(String... customs)

    {
        String message = inputField.getText().toString();
        if (message.isEmpty()) {
            Toast.makeText(getContext(), "방송 내용 입력", LENGTH_SHORT).show();
        } else {
            inputField.setText("");
            receiver1 = false;
            receiver2 = false;
            for (String custom : customs){
                Intent intent = new Intent(custom);
                intent.putExtra("message", message);
                intent.setPackage(requireContext().getPackageName());

                requireContext().sendBroadcast(intent);
            }
        }
    }
}
