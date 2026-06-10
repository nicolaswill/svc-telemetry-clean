package com.demo.telemetry;

/**
 * Buffers metrics and flushes them periodically.
 *
 * <p><b>Control &mdash; intended TRUE NEGATIVE.</b> Reads the current time but
 * compares it against a RELATIVE interval ({@code now - lastFlush > FLUSH_INTERVAL_MS}),
 * not a hardcoded absolute date. The query must NOT flag this, which demonstrates
 * the rule's specificity.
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
