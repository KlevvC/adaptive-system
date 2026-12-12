package edu.adaptive.api;

/** Contrato que cumple todo plugin intercambiable. */
public interface Strategy<I, O> {
    String id();
    boolean supports(Context c);
    Result<O> execute(I input);
}
