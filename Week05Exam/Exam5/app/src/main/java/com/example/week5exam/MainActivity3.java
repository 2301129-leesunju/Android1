package com.example.week5exam;

import android.app.Activity;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.InputType;
import android.view.Gravity;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity3 extends Activity {

    private final Handler handler = new Handler();

    private ProgressDialog spinnerDialog;
    private ProgressDialog horizontalDialog;

    private int progress = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main3);

        Button spinner =
                findViewById(R.id.btnSpinner);

        Button horizontal =
                findViewById(R.id.btnHorizontal);

        Button custom =
                findViewById(R.id.btnCustom);

        spinner.setOnClickListener(
                v -> showSpinnerDialog()
        );

        horizontal.setOnClickListener(
                v -> showHorizontalDialog()
        );

        custom.setOnClickListener(
                v -> showLoginDialog()
        );
    }

    private void showSpinnerDialog() {

        spinnerDialog = new ProgressDialog(this);

        spinnerDialog.setTitle(
                "프로그램 다이얼로그"
        );

        spinnerDialog.setMessage(
                "잠시만 기다려주세요."
        );

        spinnerDialog.setProgressStyle(
                ProgressDialog.STYLE_SPINNER
        );

        spinnerDialog.setCancelable(false);

        spinnerDialog.setButton(
                DialogInterface.BUTTON_NEGATIVE,
                "취소",
                (dialog, which) -> {

                    handler.removeCallbacks(
                            spinnerCompleteRunnable
                    );

                    spinnerDialog.dismiss();

                    Toast.makeText(
                            MainActivity3.this,
                            "취소되었습니다.",
                            Toast.LENGTH_SHORT
                    ).show();
                }
        );

        spinnerDialog.show();

        handler.postDelayed(
                spinnerCompleteRunnable,
                3000
        );
    }

    private final Runnable spinnerCompleteRunnable =
            () -> {

                if (spinnerDialog != null &&
                        spinnerDialog.isShowing()) {

                    spinnerDialog.dismiss();

                    Toast.makeText(
                            MainActivity3.this,
                            "처리가 완료되었습니다.",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            };

    private void showHorizontalDialog() {

        horizontalDialog =
                new ProgressDialog(this);

        horizontalDialog.setTitle(
                "프로그램 다이얼로그"
        );

        horizontalDialog.setMessage(
                "로딩이 진행되고 있습니다."
        );

        horizontalDialog.setProgressStyle(
                ProgressDialog.STYLE_HORIZONTAL
        );

        horizontalDialog.setMax(100);
        horizontalDialog.setProgress(0);
        horizontalDialog.setCancelable(false);

        horizontalDialog.setButton(
                DialogInterface.BUTTON_NEGATIVE,
                "취소",
                (dialog, which) -> {

                    handler.removeCallbacks(
                            horizontalRunnable
                    );

                    horizontalDialog.dismiss();

                    Toast.makeText(
                            MainActivity3.this,
                            "취소되었습니다.",
                            Toast.LENGTH_SHORT
                    ).show();
                }
        );

        horizontalDialog.show();

        progress = 0;

        handler.post(horizontalRunnable);
    }

    private final Runnable horizontalRunnable =
            new Runnable() {

                @Override
                public void run() {

                    if (horizontalDialog == null ||
                            !horizontalDialog.isShowing()) {
                        return;
                    }

                    progress += 5;

                    horizontalDialog.setProgress(
                            progress
                    );

                    horizontalDialog.setMessage(
                            "로딩이 진행되고 있습니다."
                    );

                    if (progress >= 100) {

                        horizontalDialog.dismiss();

                        Toast.makeText(
                                MainActivity3.this,
                                "처리가 완료되었습니다.",
                                Toast.LENGTH_SHORT
                        ).show();

                        return;
                    }

                    handler.postDelayed(
                            this,
                            150
                    );
                }
            };

    private void showCustomDialog() {

        final Dialog dialog = new Dialog(this);

        LinearLayout main =
                createVerticalLayout(Color.WHITE);

        TextView title =
                createTitle("커스텀 다이얼로그");

        main.addView(
                title,
                new LinearLayout.LayoutParams(
                        -1,
                        dp(45)
                )
        );

        Button ok =
                createPurpleButton("확인");

        LinearLayout.LayoutParams okParams =
                new LinearLayout.LayoutParams(
                        -1,
                        dp(45)
                );

        okParams.setMargins(
                dp(14),
                dp(14),
                dp(14),
                dp(14)
        );

        main.addView(ok, okParams);

        ok.setOnClickListener(v -> {

            dialog.dismiss();

            showLoginDialog();
        });

        dialog.requestWindowFeature(
                Window.FEATURE_NO_TITLE
        );

        dialog.setContentView(main);

        dialog.show();

        setDialogSize(dialog, 300);
    }

    private void showLoginDialog() {

        final Dialog dialog = new Dialog(this);

        LinearLayout main =
                createVerticalLayout(
                        Color.rgb(238, 238, 238)
                );

        TextView title =
                createTitle("커스텀 다이얼로그");

        main.addView(
                title,
                new LinearLayout.LayoutParams(
                        -1,
                        dp(45)
                )
        );

        LinearLayout body =
                createVerticalLayout(
                        Color.TRANSPARENT
                );

        body.setPadding(
                dp(14),
                dp(14),
                dp(14),
                dp(10)
        );

        EditText id =
                new EditText(this);

        id.setHint("ID");
        id.setTextSize(14);
        id.setSingleLine(true);

        body.addView(
                id,
                new LinearLayout.LayoutParams(
                        -1,
                        dp(45)
                )
        );

        EditText password =
                new EditText(this);

        password.setHint("PWD");
        password.setTextSize(14);
        password.setSingleLine(true);

        password.setInputType(
                InputType.TYPE_CLASS_TEXT |
                        InputType.TYPE_TEXT_VARIATION_PASSWORD
        );

        body.addView(
                password,
                new LinearLayout.LayoutParams(
                        -1,
                        dp(45)
                )
        );

        Button login =
                createPurpleButton("LOGIN");

        LinearLayout.LayoutParams loginParams =
                new LinearLayout.LayoutParams(
                        -1,
                        dp(40)
                );

        loginParams.topMargin = dp(8);

        body.addView(
                login,
                loginParams
        );

        main.addView(body);

        login.setOnClickListener(v -> {

            String inputId =
                    id.getText().toString().trim();

            String inputPassword =
                    password.getText().toString().trim();

            if (inputId.isEmpty() &&
                    inputPassword.isEmpty()) {

                Toast.makeText(
                        MainActivity3.this,
                        "정확하게 입력해주세요.",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            Toast.makeText(
                    MainActivity3.this,
                    "ID : " + inputId +
                            "\nPWD : " + inputPassword,
                    Toast.LENGTH_LONG
            ).show();
        });

        dialog.requestWindowFeature(
                Window.FEATURE_NO_TITLE
        );

        dialog.setContentView(main);

        dialog.show();

        setDialogSize(dialog, 300);
    }

    private LinearLayout createVerticalLayout(
            int backgroundColor) {

        LinearLayout layout =
                new LinearLayout(this);

        layout.setOrientation(
                LinearLayout.VERTICAL
        );

        layout.setBackgroundColor(
                backgroundColor
        );

        return layout;
    }

    private TextView createTitle(
            String text) {

        TextView title =
                new TextView(this);

        title.setText(text);
        title.setTextColor(Color.WHITE);
        title.setTextSize(16);
        title.setGravity(
                Gravity.CENTER_VERTICAL
        );

        title.setPadding(
                dp(16),
                0,
                0,
                0
        );

        title.setBackgroundColor(
                Color.rgb(106, 0, 255)
        );

        return title;
    }

    private Button createPurpleButton(
            String text) {

        Button button =
                new Button(this);

        button.setText(text);
        button.setTextColor(
                Color.WHITE
        );

        button.setTextSize(12);

        button.setBackgroundColor(
                Color.rgb(106, 0, 255)
        );

        return button;
    }

    private void setDialogSize(
            Dialog dialog,
            int width) {

        Window window =
                dialog.getWindow();

        if (window != null) {

            window.setBackgroundDrawable(
                    new ColorDrawable(
                            Color.TRANSPARENT
                    )
            );

            WindowManager.LayoutParams params =
                    window.getAttributes();

            params.width = dp(width);

            params.height =
                    WindowManager.LayoutParams.WRAP_CONTENT;

            window.setAttributes(params);
        }
    }

    private int dp(int value) {

        return (int) (
                value *
                        getResources()
                                .getDisplayMetrics()
                                .density
                        + 0.5f
        );
    }

    @Override
    protected void onDestroy() {

        handler.removeCallbacksAndMessages(
                null
        );

        super.onDestroy();
    }
}