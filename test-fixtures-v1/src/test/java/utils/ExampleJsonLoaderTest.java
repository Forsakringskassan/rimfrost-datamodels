package utils;

import org.junit.jupiter.api.Test;
import se.fk.mimer.utils.ExampleJsonLoader;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ExampleJsonLoaderTest
{
    @Test
    void loadYrkandeJSON_shouldReturnNonEmptyString() {
        String json = ExampleJsonLoader.loadYrkandeJSON();
        assertNotNull(json);
        assertFalse(json.isBlank());
    }

    @Test
    void loadYrkandeJSONLD_shouldReturnNonEmptyString() {
        String json = ExampleJsonLoader.loadYrkandeJSONLD();
        assertNotNull(json);
        assertFalse(json.isBlank());
    }

    @Test
    void loadYrkandeJSONLDWithContext_shouldReturnNonEmptyString() {
        String json = ExampleJsonLoader.loadYrkandeJSONLDWithContext();
        assertNotNull(json);
        assertFalse(json.isBlank());
    }
}
