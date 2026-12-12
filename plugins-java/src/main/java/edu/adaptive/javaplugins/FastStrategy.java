package edu.adaptive.javaplugins;

import edu.adaptive.api.*;
import edu.adaptive.domain.*;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/** Resumen rapido: primeros caracteres y palabras mas frecuentes. */
public class FastStrategy implements Strategy<Document, Summary> {
    @Override public String id() { return "fast"; }
    @Override public boolean supports(Context c) { return true; }

    @Override public Result<Summary> execute(Document in) {
        String text = in.content();
        if (text == null || text.isBlank()) return Result.fail("Documento vacio");
        String head = text.length() > 300 ? text.substring(0, 300) : text;
        List<String> keywords = Arrays.stream(text.toLowerCase().split("[^\\p{L}]+"))
            .filter(w -> w.length() > 3)
            .collect(Collectors.groupingBy(w -> w, Collectors.counting()))
            .entrySet().stream()
            .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
            .limit(5).map(Map.Entry::getKey).toList();
        return Result.ok(new Summary(head, keywords));
    }
}
