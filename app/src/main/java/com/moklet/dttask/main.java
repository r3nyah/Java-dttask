package com.moklet.dttask;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class main extends AppCompatActivity {

    private TextView timerDisplay, txtCurrentMode;
    private Button btnStart, btnPause, btnReset, btnSwitch;

    private boolean isStopwatch = true;
    private boolean isRunning = false;
    private long timeMillis = 0;
    private android.os.Handler handler = new android.os.Handler();
    private Runnable runnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // ✅ using only activity_main.xml

        // Bind UI
        timerDisplay = findViewById(R.id.timerDisplay);
        txtCurrentMode = findViewById(R.id.txtCurrentMode);
        btnStart = findViewById(R.id.btnStart);
        btnPause = findViewById(R.id.btnPause);
        btnReset = findViewById(R.id.btnReset);
        btnSwitch = findViewById(R.id.btnSwitchbg_glow_circle);

        // Neon-like animation
        ObjectAnimator pulse = ObjectAnimator.ofPropertyValuesHolder(
                timerDisplay,
                PropertyValuesHolder.ofFloat("scaleX", 1f, 1.1f, 1f),
                PropertyValuesHolder.ofFloat("scaleY", 1f, 1.1f, 1f)
        );
        pulse.setDuration(1000);
        pulse.setRepeatCount(ObjectAnimator.INFINITE);
        pulse.start();

        // Timer runnable
        runnable = new Runnable() {
            @Override
            public void run() {
                if (isRunning) {
                    if (isStopwatch) {
                        timeMillis += 1000; // Stopwatch counts up
                    } else {
                        if (timeMillis > 0) {
                            timeMillis -= 1000; // Countdown counts down
                        } else {
                            isRunning = false;
                            timerDisplay.setText("FINISHED");
                            return;
                        }
                    }
                    timerDisplay.setText(formatTime(timeMillis));
                    handler.postDelayed(this, 1000);
                }
            }
        };

        // Start
        btnStart.setOnClickListener(v -> {
            if (!isRunning) {
                isRunning = true;
                handler.post(runnable);
            }
        });

        // Pause
        btnPause.setOnClickListener(v -> isRunning = false);

        // Reset
        btnReset.setOnClickListener(v -> {
            isRunning = false;
            timeMillis = isStopwatch ? 0 : 60000; // reset: stopwatch = 0, countdown = 1 min
            timerDisplay.setText(formatTime(timeMillis));
        });

        // Switch mode
        btnSwitch.setOnClickListener(v -> {
            isRunning = false;
            isStopwatch = !isStopwatch;
            txtCurrentMode.setText(isStopwatch ? "Stopwatch Mode" : "Countdown Mode");
            btnSwitch.setText(isStopwatch ? "Switch to Countdown" : "Switch to Stopwatch");
            timeMillis = isStopwatch ? 0 : 60000; // default 1 min countdown
            timerDisplay.setText(formatTime(timeMillis));
        });

        // Default
        txtCurrentMode.setText("Stopwatch Mode");
        btnSwitch.setText("Switch to Countdown");
        timerDisplay.setText(formatTime(0));
    }

    private String formatTime(long millis) {
        long seconds = millis / 1000;
        long minutes = seconds / 60;
        long hours = minutes / 60;
        seconds %= 60;
        minutes %= 60;
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(runnable);
    }
}
