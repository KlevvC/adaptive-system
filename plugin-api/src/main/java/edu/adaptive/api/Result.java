package edu.adaptive.api;

public record Result<O>(boolean success, O value, String message) {
    public static <O> Result<O> ok(O value) { return new Result<>(true, value, "OK"); }
    public static <O> Result<O> fail(String message) { return new Result<>(false, null, message); }
}
