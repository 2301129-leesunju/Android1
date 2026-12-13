package com.example.exam11;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ReceiverActivity extends Activity {

    private TextView receiverText;
    private ImageView logoImage;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    private static final String LOGO_URL =
            "https://manage.kbu.ac.kr/resources/homepage/kor/_Img/Contents/ui_ko1.png";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_receiver);

        receiverText = findViewById(R.id.txtReceiver);
        logoImage = findViewById(R.id.imgKbuLogo);

        String message = getIntent().getStringExtra("message");
        boolean showLogo = getIntent().getBooleanExtra("showLogo", false);

        if (message != null) {
            receiverText.setText(message);
        }

        if (showLogo) {
            logoImage.setVisibility(ImageView.VISIBLE);
            loadLogo();
        }
    }

    private void loadLogo() {
        executor.execute(() -> {
            Bitmap bitmap = null;
            HttpURLConnection connection = null;

            try {
                URL url = new URL(LOGO_URL);
                connection = (HttpURLConnection) url.openConnection();
                connection.setConnectTimeout(10000);
                connection.setReadTimeout(10000);
                connection.setRequestMethod("GET");

                try (InputStream inputStream = connection.getInputStream()) {
                    bitmap = BitmapFactory.decodeStream(inputStream);
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (connection != null) {
                    connection.disconnect();
                }
            }

            Bitmap result = bitmap;

            handler.post(() -> {
                if (isFinishing() || isDestroyed()) {
                    return;
                }

                if (result != null) {
                    logoImage.setImageBitmap(result);
                    Toast.makeText(
                            ReceiverActivity.this,
                            "경복대학교 로고 다운로드 완료",
                            Toast.LENGTH_SHORT
                    ).show();
                } else {
                    Toast.makeText(
                            ReceiverActivity.this,
                            "경복대학교 로고 다운로드 실패",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            });
        });
    }

    @Override
    protected void onDestroy() {
        executor.shutdownNow();
        super.onDestroy();
    }
}
