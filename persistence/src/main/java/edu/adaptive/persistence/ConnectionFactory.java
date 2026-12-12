package edu.adaptive.persistence;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@FunctionalInterface
public interface ConnectionFactory {
    Connection get() throws SQLException;

    /** Lee DB_URL, DB_USER y DB_PASS del entorno; nunca del codigo. */
    static ConnectionFactory fromEnv() {
        String url = System.getenv().getOrDefault("DB_URL", "jdbc:h2:file:./data/adaptive");
        String user = System.getenv().getOrDefault("DB_USER", "sa");
        String pass = System.getenv().getOrDefault("DB_PASS", "");
        return () -> DriverManager.getConnection(url, user, pass);
    }
}
