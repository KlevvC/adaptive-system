package edu.adaptive.domain;

import java.util.List;

/** Configuracion leida desde JSON. */
public class AppConfig {
    public List<String> plugins = List.of(
        "edu.adaptive.javaplugins.FastStrategy",
        "edu.adaptive.javaplugins.SafeStrategy",
        "edu.adaptive.scalaplugins.PreciseStrategy");
    public int window = 5;
    public double errorThreshold = 0.2;
    public long latencyThresholdMs = 500;
    public long sizeThresholdBytes = 200_000;
    public String defaultStrategy = "precise";
}
