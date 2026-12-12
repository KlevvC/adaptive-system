package edu.adaptive.core;

import static org.junit.jupiter.api.Assertions.*;
import edu.adaptive.api.*;
import edu.adaptive.domain.*;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class CoreTest {
    public static class Dummy implements Strategy<Document, Summary> {
        public String id() { return "dummy"; }
        public boolean supports(Context c) { return true; }
        public Result<Summary> execute(Document d) { return Result.ok(new Summary("x", List.of())); }
    }

    @Test void monitorComputesAverages() {
        Monitor m = new Monitor(4);
        m.record(100, true); m.record(300, false);
        Context c = m.snapshot(10, false);
        assertEquals(200.0, c.avgLatencyMs(), 0.001);
        assertEquals(0.5, c.errorRate(), 0.001);
    }

    @Test void monitorWindowDiscardsOldSamples() {
        Monitor m = new Monitor(2);
        m.record(1, false); m.record(1, true); m.record(1, true);
        assertEquals(0.0, m.snapshot(1, false).errorRate(), 0.001);
    }

    @Test void selectorUsesFirstMatchingRule() {
        var sel = new StrategySelector(List.of(new ErrorRateRule(0.2), new LatencyRule(500, 100)), "precise");
        var d = sel.select(new Context(1000, 0, 0.9, false), Set.of("fast", "safe", "precise"));
        assertEquals("safe", d.strategyId());
    }

    @Test void selectorFallsBackToDefault() {
        var sel = new StrategySelector(List.of(new ErrorRateRule(0.2)), "precise");
        assertEquals("default", sel.select(new Context(1, 0, 0, false), Set.of("precise")).reason());
    }

    @Test void loaderBuildsValidPlugin() {
        var map = new PluginLoader().load(List.of(Dummy.class.getName()));
        assertTrue(map.containsKey("dummy"));
    }

    @Test void loaderRejectsClassThatIsNotStrategy() {
        assertThrows(PluginLoadException.class, () -> new PluginLoader().load(List.of("java.lang.String")));
    }

    @Test void loaderRejectsUnknownClass() {
        assertThrows(PluginLoadException.class, () -> new PluginLoader().load(List.of("no.existe.Clase")));
    }
}
