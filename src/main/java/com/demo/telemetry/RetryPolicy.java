package com.demo.telemetry;

/**
 * Backoff/retry policy.
 */
public class RetryPolicy {

    private final long backoffMs;
    private long lastAttempt;

    public RetryPolicy(long backoffMs) {
        this.backoffMs = backoffMs;
        this.lastAttempt = System.currentTimeMillis();
    }

    public boolean shouldRetry() {
        long now = System.currentTimeMillis();
        if (now - lastAttempt >= backoffMs) {
            lastAttempt = now;
            return true;
        }
        return false;
    }
}
