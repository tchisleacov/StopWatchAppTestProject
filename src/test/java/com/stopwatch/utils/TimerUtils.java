package com.stopwatch.utils;

public class TimerUtils {

    private TimerUtils() {
    }

    public static long parseToMillis(String time) {
        String[] parts = time.split(":");
        int minutes = Integer.parseInt(parts[0]);
        String[] secParts = parts[1].split("\\.");
        int seconds = Integer.parseInt(secParts[0]);
        int centis = Integer.parseInt(secParts[1]);
        return (minutes * 60L + seconds) * 1000L + centis * 10L;
    }
}
