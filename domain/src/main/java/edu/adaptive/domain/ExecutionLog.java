package edu.adaptive.domain;

public record ExecutionLog(Long id, String documentId, String strategyId, String reason, long latencyMs, boolean success) { }
