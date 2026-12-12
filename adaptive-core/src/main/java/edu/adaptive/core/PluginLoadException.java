package edu.adaptive.core;

public class PluginLoadException extends RuntimeException {
    public PluginLoadException(String message, Throwable cause) { super(message, cause); }
    public PluginLoadException(String message) { super(message); }
}
