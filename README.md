# svc-telemetry-clean

Metrics buffering/telemetry service for the demo namespace.

> [!NOTE]
> **Control repo — true negative.** Reads the current time but compares it against
> a **relative interval** (`now - lastFlush > FLUSH_INTERVAL_MS`), not an absolute
> date, so the query correctly does not flag it.

**Reference location:** [`MetricsFlusher.java`](src/main/java/com/demo/telemetry/MetricsFlusher.java).
