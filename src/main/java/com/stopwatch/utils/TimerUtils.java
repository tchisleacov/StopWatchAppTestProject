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

    public static void waitForSeconds(long seconds) {
        waitForMs(seconds * 1000);
    }

    public static void waitForMs(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Thread interrupted during wait execution", e);
        }
    }
}
