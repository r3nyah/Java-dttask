package com.moklet.dttask.src;

public class countdown extends basetimer {

    private static final long START_TIME = 5 * 60 * 1000; // 5 minutes

    public countdown(timerstatelistener listener) {
        super(listener);
        currentTimeMillis = START_TIME;
    }

    @Override
    public void updateTime() {
        if (currentTimeMillis > 0) {
            currentTimeMillis -= 1000;
            if (currentTimeMillis <= 0) {
                isRunning = false;
                if (listener != null) listener.onTimerFinished();
            }
        }
    }

    @Override
    public long getInitialTime() {
        return START_TIME;
    }

    @Override
    public boolean isFinished() {
        return currentTimeMillis <= 0;
    }
}
