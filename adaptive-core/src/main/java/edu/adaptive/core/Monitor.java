package edu.adaptive.core;

import edu.adaptive.api.Context;
import java.util.ArrayDeque;
import java.util.Deque;

/** Mide latencia media y tasa de error en una ventana deslizante. */
public class Monitor {
    private record Sample(long latencyMs, boolean ok) { }
    private final Deque<Sample> samples = new ArrayDeque<>();
    private final int window;

    public Monitor(int window) { this.window = window; }

    public void record(long latencyMs, boolean ok) {
        samples.addLast(new Sample(latencyMs, ok));
        while (samples.size() > window) samples.removeFirst();
    }

    public Context snapshot(long documentSize, boolean precisionRequired) {
        double avg = samples.stream().mapToLong(Sample::latencyMs).average().orElse(0);
        double err = samples.isEmpty() ? 0 : (double) samples.stream().filter(s -> !s.ok()).count() / samples.size();
        return new Context(documentSize, avg, err, precisionRequired);
    }
}
