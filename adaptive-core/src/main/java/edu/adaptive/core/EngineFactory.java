package edu.adaptive.core;

import edu.adaptive.domain.*;
import java.util.List;

public final class EngineFactory {
    private EngineFactory() { }

    public static AdaptiveEngine create(AppConfig cfg, LogRepository repo) {
        var plugins = new PluginLoader().load(cfg.getPlugins());

        List<Rule> rules = List.of(
            new ErrorRateRule(cfg.getErrorThreshold()),
            new LatencyRule(
                cfg.getLatencyThresholdMs(),
                cfg.getSizeThresholdBytes()
            )
        );

        return new AdaptiveEngine(
            plugins,
            new Monitor(cfg.getWindow()),
            new StrategySelector(rules, cfg.getDefaultStrategy()),
            repo
        );
    }
}
