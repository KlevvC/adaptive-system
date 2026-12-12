package edu.adaptive.core;

import edu.adaptive.api.Strategy;
import edu.adaptive.domain.Document;
import edu.adaptive.domain.Summary;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Descubre, valida y construye plugins mediante Reflection. */
public class PluginLoader {
    @SuppressWarnings("unchecked")
    public Map<String, Strategy<Document, Summary>> load(List<String> classNames) {
        Map<String, Strategy<Document, Summary>> result = new LinkedHashMap<>();
        for (String name : classNames) {
            try {
                Class<?> c = Class.forName(name);
                if (!Strategy.class.isAssignableFrom(c)) {
                    throw new PluginLoadException(name + " no implementa Strategy");
                }
                Strategy<Document, Summary> s =
                    (Strategy<Document, Summary>) c.getDeclaredConstructor().newInstance();
                if (result.putIfAbsent(s.id(), s) != null) {
                    throw new PluginLoadException("id duplicado: " + s.id());
                }
            } catch (ReflectiveOperationException e) {
                throw new PluginLoadException("No se pudo cargar " + name, e);
            }
        }
        return result;
    }
}
