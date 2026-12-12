package edu.adaptive.launcher;

import edu.adaptive.core.AdaptiveEngine;
import edu.adaptive.core.EngineFactory;
import edu.adaptive.domain.AppConfig;
import edu.adaptive.domain.Document;
import edu.adaptive.persistence.*;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        var env = System.getenv();
        AppConfig cfg = ConfigLoader.load(Path.of(env.getOrDefault("APP_CONFIG", "config/config.json")));
        ConnectionFactory cf = ConnectionFactory.fromEnv();
        SchemaLoader.apply(cf, Path.of(env.getOrDefault("DB_SCHEMA", "db/schema.sql")));
        JdbcLogRepository repo = new JdbcLogRepository(cf);
        AdaptiveEngine engine = EngineFactory.create(cfg, repo);

        Document small = new Document("small", "corto.txt",
            "Java permite plugins. Reflection descubre clases en tiempo de ejecucion. Scala corre en la misma JVM.");
        Document big = new Document("big", "grande.txt", "palabra ".repeat(40_000));
        Document broken1 = new Document("broken1", "roto1.txt", null);
        Document broken2 = new Document("broken2", "roto2.txt", null);

        for (Document d : new Document[] {small, big, broken1, broken2, small}) {
            var r = engine.process(d, true);
            System.out.println(d.id() + " -> " + (r.success() ? "OK" : "FALLO: " + r.message()));
        }
        System.out.println("--- Registro ---");
        repo.findAll().forEach(l -> System.out.printf("#%d doc=%s plugin=%s razon=%s %dms ok=%b%n",
            l.id(), l.documentId(), l.strategyId(), l.reason(), l.latencyMs(), l.success()));
    }
}
