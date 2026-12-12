package edu.adaptive.domain;

import edu.adaptive.api.Context;

public class ErrorRateRule extends AbstractRule {
    private final double threshold;
    public ErrorRateRule(double threshold) { super("error-rate>" + threshold, "safe"); this.threshold = threshold; }
    @Override protected boolean applies(Context c) { return c.errorRate() > threshold; }
}
