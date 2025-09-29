package com.moklet.dttask.src;

public class stopwatch extends basetimer {

    public stopwatch(timerstatelistener listener) {
        super(listener);
        currentTimeMillis = 0;
    }

    @Override
    public void updateTime() {
        currentTimeMillis += 1000;
    }

    @Override
    public long getInitialTime() {
        return 0;
    }

    @Override
    public boolean isFinished() {
        return false; // Stopwatch never finishes
    }
}
