package com.example.exam11;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;

public class BatteryActivity extends Activity {

    private TextView txtCount;
    private TextView txtConnection;
    private TextView txtStatus;
    private TextView txtPercent;
    private ProgressBar batteryProgress;

    private int receiveCount = 0;

    private final BroadcastReceiver batteryReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }

            receiveCount++;

            int level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
            int scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, 100);
            int status = intent.getIntExtra(BatteryManager.EXTRA_STATUS, -1);

            int percent = 0;

            if (level >= 0 && scale > 0) {
                percent = Math.round(level * 100f / scale);
            }

            String statusText;

            switch (status) {
                case BatteryManager.BATTERY_STATUS_CHARGING:
                    statusText = "충전 중";
                    break;
                case BatteryManager.BATTERY_STATUS_DISCHARGING:
                    statusText = "방전 중";
                    break;
                case BatteryManager.BATTERY_STATUS_FULL:
                    statusText = "충전 완료";
                    break;
                case BatteryManager.BATTERY_STATUS_NOT_CHARGING:
                    statusText = "충전 안 함";
                    break;
                default:
                    statusText = "알 수 없음";
                    break;
            }

            txtCount.setText("수신 회수 : " + receiveCount);
            txtConnection.setText("연결 : Battery");
            txtStatus.setText("상태 : " + statusText);
            batteryProgress.setProgress(percent);
            txtPercent.setText(percent + " %");
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_battery);

        txtCount = findViewById(R.id.txtCount);
        txtConnection = findViewById(R.id.txtConnection);
        txtStatus = findViewById(R.id.txtStatus);
        txtPercent = findViewById(R.id.txtPercent);
        batteryProgress = findViewById(R.id.batteryProgress);
    }

    @Override
    protected void onStart() {
        super.onStart();

        IntentFilter filter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
        registerReceiver(batteryReceiver, filter);
    }

    @Override
    protected void onStop() {
        super.onStop();
        unregisterReceiver(batteryReceiver);
    }
}
