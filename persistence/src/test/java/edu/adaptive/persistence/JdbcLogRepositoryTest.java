package edu.adaptive.persistence;

import static org.junit.jupiter.api.Assertions.*;
import edu.adaptive.domain.ExecutionLog;
import java.nio.file.Path;
import java.sql.DriverManager;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class JdbcLogRepositoryTest {
    private JdbcLogRepository repo;

    @BeforeEach void setUp() {
        String url = "jdbc:h2:mem:p" + System.nanoTime() + ";DB_CLOSE_DELAY=-1";
        ConnectionFactory cf = () -> DriverManager.getConnection(url, "sa", "");
        SchemaLoader.apply(cf, Path.of("..", "db", "schema.sql"));
        repo = new JdbcLogRepository(cf);
    }

    @Test void crudCycle() {
        ExecutionLog saved = repo.save(new ExecutionLog(null, "d1", "fast", "size", 12, true));
        assertNotNull(saved.id());
        assertEquals("fast", repo.findById(saved.id()).orElseThrow().strategyId());
        assertTrue(repo.updateReason(saved.id(), "nuevo"));
        assertEquals("nuevo", repo.findById(saved.id()).orElseThrow().reason());
        assertEquals(1, repo.findAll().size());
        assertTrue(repo.delete(saved.id()));
        assertTrue(repo.findById(saved.id()).isEmpty());
    }
}
