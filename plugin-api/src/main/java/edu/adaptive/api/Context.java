package edu.adaptive.api;

/** Estado medido por el monitor y tamano de la entrada actual. */
public record Context(long documentSize, double avgLatencyMs, double errorRate, boolean precisionRequired) { }
