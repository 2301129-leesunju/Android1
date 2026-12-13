package com.example.exam11;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SenderActivity extends AppCompatActivity {

    public static final String ACTION_DYNAMIC =
            "com.example.broadcast.DYNAMIC_EVENT";

    public static final String ACTION_STATIC =
            "com.example.broadcast.STATIC_EVENT";

    private boolean registered = false;

    private final BroadcastReceiver receiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {

            String message = intent.getStringExtra("message");

            if (message != null) {
                Toast.makeText(
                        context,
                        message,
                        Toast.LENGTH_SHORT
                ).show();

                openReceiver(message);
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sender);

        Button dynamic = findViewById(R.id.btnDynamic);
        Button statik = findViewById(R.id.btnStatic);

        dynamic.setOnClickListener(v -> {

            Intent intent = new Intent(ACTION_DYNAMIC);
            intent.setPackage(getPackageName());
            intent.putExtra(
                    "message",
                    "동적 Broadcast 수신 완료"
            );

            sendBroadcast(intent);
        });

        statik.setOnClickListener(v -> {
            String message = "정적 Broadcast 수신 완료";

            Intent intent = new Intent(ACTION_STATIC);
            intent.setPackage(getPackageName());
            intent.putExtra("message", message);
            sendBroadcast(intent);

            Intent receiverIntent = new Intent(SenderActivity.this, ReceiverActivity.class);
            receiverIntent.putExtra("message", message);
            receiverIntent.putExtra("showLogo", true);
            startActivity(receiverIntent);
        });
    }

    @Override
    protected void onStart() {
        super.onStart();

        IntentFilter filter = new IntentFilter(ACTION_DYNAMIC);

        registerReceiver(
                receiver,
                filter,
                Context.RECEIVER_NOT_EXPORTED
        );

        registered = true;
    }

    private void openReceiver(String message) {

        Intent intent = new Intent(
                SenderActivity.this,
                ReceiverActivity.class
        );

        intent.putExtra("message", message);

        startActivity(intent);
    }

    @Override
    protected void onStop() {

        if (registered) {
            unregisterReceiver(receiver);
            registered = false;
        }

        super.onStop();
    }
}