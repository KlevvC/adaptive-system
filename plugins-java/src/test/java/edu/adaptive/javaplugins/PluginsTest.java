package edu.adaptive.javaplugins;

import static org.junit.jupiter.api.Assertions.*;
import edu.adaptive.api.Strategy;
import edu.adaptive.domain.*;
import org.junit.jupiter.api.Test;

class PluginsTest {
    private final Document doc = new Document("1", "a.txt", "Java reflection permite descubrir clases. Java es potente y reflection es flexible.");

    @Test void fastProducesKeywords() {
        var r = new FastStrategy().execute(doc);
        assertTrue(r.success());
        assertTrue(r.value().keywords().contains("java"));
    }

    @Test void safeHandlesControlCharacters() {
        var r = new SafeStrategy().execute(new Document("2", "b", "hola\u0000 mundo texto largo"));
        assertTrue(r.success());
        assertFalse(r.value().text().contains("\u0000"));
    }

    @Test void bothFailOnEmpty() {
        Strategy<Document, Summary> f = new FastStrategy(), s = new SafeStrategy();
        assertFalse(f.execute(new Document("3", "c", " ")).success());
        assertFalse(s.execute(new Document("4", "d", null)).success());
    }
}
