package com.demo.telemetry;

/**
 * Buffers metrics and flushes them periodically.
 */
public class MetricsFlusher {

    private static final long FLUSH_INTERVAL_MS = 5_000L;
    private long lastFlush = System.currentTimeMillis();

    public void maybeFlush(MetricSink sink) {
        long now = System.currentTimeMillis();
        if (now - lastFlush > FLUSH_INTERVAL_MS) {
            sink.flush();
            lastFlush = now;
        }
    }
}

interface MetricSink {
    void flush();
}
