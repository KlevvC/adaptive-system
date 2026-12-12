package edu.adaptive.domain;

import static org.junit.jupiter.api.Assertions.*;
import edu.adaptive.api.Context;
import org.junit.jupiter.api.Test;

class RulesTest {
    @Test void errorRuleApplies() {
        assertEquals("safe", new ErrorRateRule(0.2).evaluate(new Context(10, 0, 0.5, false)).orElseThrow());
    }
    @Test void errorRuleDoesNotApply() {
        assertTrue(new ErrorRateRule(0.2).evaluate(new Context(10, 0, 0.1, false)).isEmpty());
    }
    @Test void latencyRuleBySize() {
        assertEquals("fast", new LatencyRule(500, 1000).evaluate(new Context(5000, 0, 0, false)).orElseThrow());
    }
    @Test void latencyRuleByLatency() {
        assertEquals("fast", new LatencyRule(500, 1000).evaluate(new Context(10, 900, 0, false)).orElseThrow());
    }
}
