package edu.adaptive.persistence;

import com.google.gson.Gson;
import edu.adaptive.domain.AppConfig;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ConfigLoader {
    private ConfigLoader() { }

    public static AppConfig load(Path file) {
        try {
            return new Gson().fromJson(Files.readString(file), AppConfig.class);
        } catch (IOException e) {
            throw new PersistenceException("No se pudo leer " + file, e);
        }
    }
}
