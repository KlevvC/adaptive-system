package edu.adaptive.persistence;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public final class SchemaLoader {
    private SchemaLoader() { }

    public static void apply(ConnectionFactory cf, Path schema) {
        try (Connection c = cf.get(); Statement st = c.createStatement()) {
            for (String sql : Files.readString(schema).split(";")) {
                if (!sql.isBlank()) st.execute(sql);
            }
        } catch (SQLException | IOException e) {
            throw new PersistenceException("No se pudo aplicar el esquema", e);
        }
    }
}
