package se.fk.mimer.datamodel.ersattning;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.ErsattningFixtures;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.ersattning.Ersattning;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ErsattningValidationTest
{
    private static ValidatorFactory factory;
    private static Validator validator;
    ObjectMapper mapper = new ObjectMapper()
            .registerModule( new JavaTimeModule() )
            .registerModule( new Jdk8Module() )
            .enable( DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY )
            .configure( SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false )
            .disable( DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES );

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
    void valid_ersattning_hasNoViolations() {
        Ersattning ersattning = ErsattningFixtures.createErsattning();
        var violations = validator.validate( ersattning );
        assertTrue(violations.isEmpty(), () -> "Violations: " + violations);
    }

    @Test
    void ersattning_can_be_serialized()
    {
        Ersattning ersattning = ErsattningFixtures.createErsattning();
        assertDoesNotThrow( () -> mapper.writeValueAsString( ersattning ) );
    }

    @Test
    void ersattning_json_string_can_be_deserialized() throws JsonProcessingException
    {
        Ersattning ersattning = ErsattningFixtures.createErsattning();
        String ersJson = mapper.writeValueAsString( ersattning );
        assertDoesNotThrow( () -> mapper.readValue( ersJson, Ersattning.class ) );
        Ersattning deserializedErsattning = mapper.readValue( ersJson, Ersattning.class );
        assertEquals( ersattning.getId(), deserializedErsattning.getId() );
    }
}
