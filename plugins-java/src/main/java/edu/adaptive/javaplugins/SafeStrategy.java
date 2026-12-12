package edu.adaptive.javaplugins;

import edu.adaptive.api.*;
import edu.adaptive.domain.*;
import java.util.Arrays;
import java.util.List;

/** Resumen seguro: sanea el texto y limita su tamano antes de procesar. */
public class SafeStrategy implements Strategy<Document, Summary> {
    private static final int MAX_CHARS = 100_000;

    @Override public String id() { return "safe"; }
    @Override public boolean supports(Context c) { return true; }

    @Override public Result<Summary> execute(Document in) {
        String text = in.content();
        if (text == null || text.isBlank()) return Result.fail("Documento vacio");
        String clean = text.replaceAll("[\\p{Cntrl}&&[^\\n\\t]]", " ");
        if (clean.length() > MAX_CHARS) clean = clean.substring(0, MAX_CHARS);
        String head = clean.length() > 200 ? clean.substring(0, 200) : clean;
        List<String> keywords = Arrays.stream(clean.toLowerCase().split("[^\\p{L}]+"))
            .filter(w -> w.length() > 4).distinct().limit(3).toList();
        return Result.ok(new Summary(head, keywords));
    }
}
