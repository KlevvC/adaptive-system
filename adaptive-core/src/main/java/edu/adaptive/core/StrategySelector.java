package edu.adaptive.core;

import edu.adaptive.api.Context;
import edu.adaptive.domain.Rule;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class StrategySelector {
    private final List<Rule> rules;
    private final String defaultId;

    public StrategySelector(List<Rule> rules, String defaultId) {
        this.rules = List.copyOf(rules);
        this.defaultId = defaultId;
    }

    public Decision select(Context c, Set<String> available) {
        for (Rule r : rules) {
            Optional<String> target = r.evaluate(c);
            if (target.isPresent() && available.contains(target.get())) {
                return new Decision(target.get(), r.name());
            }
        }
        if (available.contains(defaultId)) return new Decision(defaultId, "default");
        return available.stream().findFirst()
            .map(id -> new Decision(id, "fallback-first-available"))
            .orElseThrow(() -> new IllegalStateException("Sin plugins disponibles"));
    }
}
