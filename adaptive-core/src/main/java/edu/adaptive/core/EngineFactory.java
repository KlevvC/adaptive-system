package edu.adaptive.core;

import edu.adaptive.domain.*;
import java.util.List;

public final class EngineFactory {
    private EngineFactory() { }

    public static AdaptiveEngine create(AppConfig cfg, LogRepository repo) {
        var plugins = new PluginLoader().load(cfg.plugins);
        List<Rule> rules = List.of(
            new ErrorRateRule(cfg.errorThreshold),
            new LatencyRule(cfg.latencyThresholdMs, cfg.sizeThresholdBytes));
        return new AdaptiveEngine(plugins, new Monitor(cfg.window),
            new StrategySelector(rules, cfg.defaultStrategy), repo);
    }
}
