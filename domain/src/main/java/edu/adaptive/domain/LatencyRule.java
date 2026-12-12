package edu.adaptive.domain;

import edu.adaptive.api.Context;

public class LatencyRule extends AbstractRule {
    private final long maxLatencyMs;
    private final long maxSize;
    public LatencyRule(long maxLatencyMs, long maxSize) {
        super("latency>" + maxLatencyMs + "ms or size>" + maxSize, "fast");
        this.maxLatencyMs = maxLatencyMs;
        this.maxSize = maxSize;
    }
    @Override protected boolean applies(Context c) {
        return c.avgLatencyMs() > maxLatencyMs || c.documentSize() > maxSize;
    }
}
