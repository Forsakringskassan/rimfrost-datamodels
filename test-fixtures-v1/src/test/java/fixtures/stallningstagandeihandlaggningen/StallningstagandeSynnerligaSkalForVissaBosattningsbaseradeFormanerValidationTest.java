package fixtures.stallningstagandeihandlaggningen;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner;
import se.fk.mimer.fixtures.stallningstagandeihandlaggningen.StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormanerFixtures;
import testUtils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.*;

public class StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormanerValidationTest {

    private static ValidatorFactory factory;
    private static Validator validator;
    private static final ObjectMapper mapper = ObjectMapperProducer.getStaticObjectMapper();

    @BeforeAll
    static void setupValidator() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        factory.close();
    }

    @Test
    void valid_synnerligaSkal_hasNoViolations() {
        StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner entity =
                StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormanerFixtures
                        .createStallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner();

        var violations = validator.validate(entity);
        assertTrue(violations.isEmpty(), () -> "Violations: " + violations);
    }

    @Test
    void valid_synnerligaSkal_canBeSerialized() {
        StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner entity =
                StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormanerFixtures
                        .createStallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner();

        assertDoesNotThrow(() -> mapper.writeValueAsString(entity));
    }

    @Test
    void valid_synnerligaSkal_canBeDeserialized() throws JsonProcessingException {
        StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner entity =
                StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormanerFixtures
                        .createStallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner();

        String json = mapper.writeValueAsString(entity);

        // Serialisering → deserialisering får inte kasta exception
        assertDoesNotThrow(() -> mapper.readValue(json,
                StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner.class));

        // Verifiera att nyckelfältet (t.ex. id) bevaras efter round‑trip
        StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner deserialized =
                mapper.readValue(json,
                        StallningstagandeSynnerligaSkalForVissaBosattningsbaseradeFormaner.class);

        assertEquals(entity.getId(), deserialized.getId(),
                "Id‑värdet bör vara detsamma före och efter (de)serialisering");
    }
}