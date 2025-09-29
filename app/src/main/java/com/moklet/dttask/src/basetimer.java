package com.moklet.dttask.src;

import android.os.Handler;
import android.os.Looper;

public abstract class basetimer {
    protected long currentTimeMillis;
    protected boolean isRunning = false;
    protected timerstatelistener listener;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable ticker = new Runnable() {
        @Override
        public void run() {
            if (isRunning) {
                updateTime();
                if (listener != null) listener.onTimeUpdate(currentTimeMillis);
                handler.postDelayed(this, 1000);
            }
        }
    };

    public basetimer(timerstatelistener listener) {
        this.listener = listener;
    }

    public void start() {
        if (!isRunning) {
            isRunning = true;
            handler.post(ticker);
        }
    }

    public void pause() {
        isRunning = false;
    }

    public void reset() {
        isRunning = false;
        currentTimeMillis = getInitialTime();
        if (listener != null) listener.onTimeUpdate(currentTimeMillis);
    }

    public abstract void updateTime();
    public abstract long getInitialTime();
    public abstract boolean isFinished();
}
