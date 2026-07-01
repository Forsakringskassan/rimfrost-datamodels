package se.fk.mimer.utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class ExampleJsonLoader {

    public static String loadYrkandeJSON() {
        return loadResource("/examplejson/YrkandeExempelJSON.json");
    }

    public static String loadYrkandeJSONLD() {
        return loadResource("/examplejson/YrkandeExempelJSONLD.json");
    }

    public static String loadYrkandeJSONLDWithContext() {
        return loadResource("/examplejson/YrkandeExempelJSONLDWithContext.json");
    }

    private static String loadResource(String path) {
        try ( InputStream is = ExampleJsonLoader.class.getResourceAsStream(path)) {
            if (is == null) throw new IllegalStateException("Resource not found: " + path);
            return new String(is.readAllBytes(), StandardCharsets.UTF_8);
        } catch ( IOException e) {
            throw new IllegalStateException("Failed to load resource: " + path, e);
        }
    }
}