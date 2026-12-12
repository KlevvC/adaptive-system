package edu.adaptive.domain;

import edu.adaptive.api.Context;
import java.util.Optional;

public abstract class AbstractRule implements Rule {
    private final String name;
    private final String target;

    protected AbstractRule(String name, String target) {
        this.name = name;
        this.target = target;
    }

    protected abstract boolean applies(Context c);

    @Override public final Optional<String> evaluate(Context c) {
        return applies(c) ? Optional.of(target) : Optional.empty();
    }

    @Override public String name() { return name; }
}
