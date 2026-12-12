package edu.adaptive.domain;

import java.util.List;

/** Configuracion leida desde JSON. */
public class AppConfig {

    private List<String> plugins = List.of(
        "edu.adaptive.javaplugins.FastStrategy",
        "edu.adaptive.javaplugins.SafeStrategy",
        "edu.adaptive.scalaplugins.PreciseStrategy"
    );

    private int window = 5;
    private double errorThreshold = 0.2;
    private long latencyThresholdMs = 500;
    private long sizeThresholdBytes = 200_000;
    private String defaultStrategy = "precise";

    public List<String> getPlugins() {
        return plugins;
    }

    public int getWindow() {
        return window;
    }

    public double getErrorThreshold() {
        return errorThreshold;
    }

    public long getLatencyThresholdMs() {
        return latencyThresholdMs;
    }

    public long getSizeThresholdBytes() {
        return sizeThresholdBytes;
    }

    public String getDefaultStrategy() {
        return defaultStrategy;
    }
}
