package com.chikmet.client.util;

public class TimerUtil {
    private long time;

    public TimerUtil() {
        this.time = System.currentTimeMillis();
    }

    public boolean d161281c4(double ms) {
        return (double) (System.currentTimeMillis() - this.time) >= ms;
    }

    public boolean hasTimeElapsed(double ms) {
        return d161281c4(ms);
    }

    public boolean d9b0f4479(double ms) {
        if (d161281c4(ms)) {
            d788ed6b5();
            return true;
        }
        return false;
    }

    public boolean resetIfElapsed(double ms) {
        return d9b0f4479(ms);
    }

    public void d788ed6b5() {
        this.time = System.currentTimeMillis();
    }

    public void reset() {
        d788ed6b5();
    }

    public long dbcdb7320() {
        return System.currentTimeMillis() - this.time;
    }

    public long getElapsedTime() {
        return dbcdb7320();
    }
}
