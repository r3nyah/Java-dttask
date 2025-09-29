package com.moklet.dttask.src;

import android.content.Context;
import android.content.SharedPreferences;

public class timermanager {
    private basetimer currentTimer;
    private boolean isStopwatchMode = true;
    private final timerstatelistener listener;

    private static final String PREFS = "timer_prefs";
    private static final String KEY_TIME = "time";
    private static final String KEY_MODE = "mode";

    public timermanager(timerstatelistener listener) {
        this.listener = listener;
        switchToStopwatch();
    }

    public void startTimer() {
        currentTimer.start();
    }

    public void pauseTimer() {
        currentTimer.pause();
    }

    public void resetTimer() {
        currentTimer.reset();
    }

    public void switchMode() {
        if (isStopwatchMode) {
            switchToCountdown();
        } else {
            switchToStopwatch();
        }
    }

    private void switchToStopwatch() {
        isStopwatchMode = true;
        currentTimer = new stopwatch(listener);
        currentTimer.reset();
    }

    private void switchToCountdown() {
        isStopwatchMode = false;
        currentTimer = new countdown(listener);
        currentTimer.reset();
    }

    public String getModeName() {
        return isStopwatchMode ? "Stopwatch Mode" : "Countdown Mode";
    }

    public String getSwitchButtonText() {
        return isStopwatchMode ? "Switch to Countdown" : "Switch to Stopwatch";
    }

    public void saveState(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        prefs.edit()
                .putLong(KEY_TIME, currentTimer.currentTimeMillis)
                .putBoolean(KEY_MODE, isStopwatchMode)
                .apply();
    }

    public void restoreState(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        long time = prefs.getLong(KEY_TIME, 0);
        isStopwatchMode = prefs.getBoolean(KEY_MODE, true);

        if (isStopwatchMode) {
            currentTimer = new stopwatch(listener);
        } else {
            currentTimer = new countdown(listener);
        }
        currentTimer.currentTimeMillis = time;
        if (listener != null) listener.onTimeUpdate(time);
    }

    public void dispose() {
        if (currentTimer != null) currentTimer.pause();
    }
}
