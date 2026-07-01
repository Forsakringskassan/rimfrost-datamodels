package fixtures.regel;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.regel.Regel;
import se.fk.mimer.fixtures.regel.RegelFixtures;
import testUtils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RegelValidationTest
{
    private static ValidatorFactory factory;
    private static Validator validator;
    private static ObjectMapper mapper = ObjectMapperProducer.getStaticObjectMapper();

    @BeforeAll
    static void setupValidator()
    {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void tearDown()
    {
        factory.close();
    }

    @Test
    void valid_regel_hasNoViolations()
    {
        Regel regel = RegelFixtures.createGodkandRegel1();
        var violations = validator.validate( regel );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_regel_canBeSerialized()
    {
        Regel regel = RegelFixtures.createGodkandRegel1();
        assertDoesNotThrow( () -> mapper.writeValueAsString( regel ) );
    }

    @Test
    void valid_regel_canBeDeserialized() throws JsonProcessingException
    {
        Regel regel = RegelFixtures.createGodkandRegel1();
        String regelJson = mapper.writeValueAsString( regel );
        assertDoesNotThrow( () -> mapper.readValue( regelJson, Regel.class ) );
        Regel deserializedRegel = mapper.readValue( regelJson, Regel.class );
        assertEquals( regel.getId(), deserializedRegel.getId() );
    }
}
