package edu.adaptive.launcher;

import static org.junit.jupiter.api.Assertions.*;
import edu.adaptive.core.AdaptiveEngine;
import edu.adaptive.core.EngineFactory;
import edu.adaptive.domain.*;
import edu.adaptive.persistence.*;
import java.nio.file.Path;
import java.sql.DriverManager;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ScenariosTest {
    private AdaptiveEngine engine;
    private LogRepository repo;
    private final Document small = new Document("s", "s.txt", "Java usa Reflection. Scala convive con Java en la JVM. Los plugins son intercambiables.");

    @BeforeEach void setUp() {
        String url = "jdbc:h2:mem:l" + System.nanoTime() + ";DB_CLOSE_DELAY=-1";
        ConnectionFactory cf = () -> DriverManager.getConnection(url, "sa", "");
        SchemaLoader.apply(cf, Path.of("..", "db", "schema.sql"));
        repo = new JdbcLogRepository(cf);
        engine = EngineFactory.create(new AppConfig(), repo);
    }

    private String lastPlugin() { List<ExecutionLog> all = repo.findAll(); return all.get(all.size() - 1).strategyId(); }

    @Test void scenario1_smallHealthyUsesPreciseScala() {
        assertTrue(engine.process(small, true).success());
        assertEquals("precise", lastPlugin());
    }

    @Test void scenario2_bigDocumentUsesFast() {
        assertTrue(engine.process(new Document("b", "b", "palabra ".repeat(40_000)), false).success());
        assertEquals("fast", lastPlugin());
    }

    @Test void scenario3_errorsSwitchToSafe() {
        for (int i = 0; i < 3; i++) engine.monitor().record(10, false);
        assertTrue(engine.process(small, false).success());
        assertEquals("safe", lastPlugin());
        assertTrue(repo.findAll().get(0).reason().startsWith("error-rate"));
    }
}
