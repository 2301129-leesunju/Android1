package com.example.exam11;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DeviceActivity extends AppCompatActivity {

    private TextView deviceText;
    private boolean registered = false;

    private final BroadcastReceiver deviceReceiver =
            new BroadcastReceiver() {

                @Override
                public void onReceive(Context context, Intent intent) {

                    String action = intent.getAction();
                    String message = "";

                    if (Intent.ACTION_POWER_CONNECTED.equals(action)) {

                        message = "전원 연결됨";

                    } else if (Intent.ACTION_POWER_DISCONNECTED.equals(action)) {

                        message = "전원 분리됨";

                    } else if (Intent.ACTION_HEADSET_PLUG.equals(action)) {

                        int state = intent.getIntExtra("state", -1);
                        String name = intent.getStringExtra("name");
                        int microphone = intent.getIntExtra("microphone", 0);

                        if (state == 1) {

                            message = "Headset 연결 되었습니다.\n" +
                                    "종류 : " + name + "\n" +
                                    "마이크 : " +
                                    (microphone == 1 ? "있음" : "기타");

                        } else if (state == 0) {

                            message = "Headset 분리되었습니다.";

                        }
                    }

                    if (!message.isEmpty()) {

                        deviceText.setText(message);

                        Toast.makeText(
                                context,
                                message,
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }
            };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_device);

        deviceText = findViewById(R.id.txtDevice);
    }

    @Override
    protected void onStart() {
        super.onStart();

        IntentFilter filter = new IntentFilter();

        filter.addAction(Intent.ACTION_POWER_CONNECTED);
        filter.addAction(Intent.ACTION_POWER_DISCONNECTED);
        filter.addAction(Intent.ACTION_HEADSET_PLUG);

        registerReceiver(
                deviceReceiver,
                filter,
                Context.RECEIVER_EXPORTED
        );

        registered = true;

        Intent sticky = registerReceiver(
                null,
                new IntentFilter(Intent.ACTION_HEADSET_PLUG)
        );

        if (sticky != null &&
                sticky.getIntExtra("state", 0) == 1) {

            String name = sticky.getStringExtra("name");

            int microphone = sticky.getIntExtra(
                    "microphone", 0
            );

            deviceText.setText(
                    "Headset 연결 되었습니다.\n" +
                            "종류 : " + name + "\n" +
                            "마이크 : " +
                            (microphone == 1 ? "있음" : "기타")
            );
        }
    }

    @Override
    protected void onStop() {

        if (registered) {
            unregisterReceiver(deviceReceiver);
            registered = false;
        }

        super.onStop();
    }
}