package edu.adaptive.core;

import edu.adaptive.api.Context;
import edu.adaptive.api.Result;
import edu.adaptive.api.Strategy;
import edu.adaptive.domain.Document;
import edu.adaptive.domain.ExecutionLog;
import edu.adaptive.domain.LogRepository;
import edu.adaptive.domain.Summary;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

/** Nucleo: conoce Strategy, nunca una clase concreta. */
public class AdaptiveEngine {
    private final Map<String, Strategy<Document, Summary>> plugins;
    private final Monitor monitor;
    private final StrategySelector selector;
    private final LogRepository repo;

    public AdaptiveEngine(Map<String, Strategy<Document, Summary>> plugins, Monitor monitor,
                          StrategySelector selector, LogRepository repo) {
        this.plugins = plugins;
        this.monitor = monitor;
        this.selector = selector;
        this.repo = repo;
    }

    public Monitor monitor() { return monitor; }

    public Result<Summary> process(Document doc, boolean precisionRequired) {
        long size = doc.content() == null ? 0 : doc.content().length();
        Context ctx = monitor.snapshot(size, precisionRequired);
        Set<String> available = plugins.entrySet().stream()
            .filter(e -> e.getValue().supports(ctx))
            .map(Map.Entry::getKey)
            .collect(Collectors.toCollection(LinkedHashSet::new));
        Decision d = selector.select(ctx, available);
        Strategy<Document, Summary> s = plugins.get(d.strategyId());

        long t0 = System.nanoTime();
        Result<Summary> r;
        try {
            r = s.execute(doc);
        } catch (RuntimeException e) {
            r = Result.fail(String.valueOf(e.getMessage()));
        }
        long ms = (System.nanoTime() - t0) / 1_000_000;
        monitor.record(ms, r.success());
        repo.save(new ExecutionLog(null, doc.id(), s.id(), d.reason(), ms, r.success()));
        return r;
    }
}
