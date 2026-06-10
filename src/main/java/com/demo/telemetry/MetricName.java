package com.demo.telemetry;

/** Metric name helpers. */
public final class MetricName {

    private MetricName() {
    }

    public static String sanitize(String name) {
        return name == null ? "" : name.replaceAll("[^a-zA-Z0-9_.]", "_");
    }

    public static String namespaced(String prefix, String name) {
        return sanitize(prefix) + "." + sanitize(name);
    }
}
