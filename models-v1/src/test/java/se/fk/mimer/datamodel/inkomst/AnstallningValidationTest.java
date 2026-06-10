package se.fk.mimer.datamodel.inkomst;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.inkomst.AnstallningFixtures;
import se.fk.mimer.datamodel.inkomst.anstallning.Anstallning;
import se.fk.mimer.datamodel.inkomst.anstallning.Bisyssla;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AnstallningValidationTest
{
    private static ValidatorFactory factory;
    private static Validator validator;
    ObjectMapper mapper = ObjectMapperProducer.getStaticObjectMapper();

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
    void valid_anstallning_hasNoViolations()
    {
        Anstallning anstallning = AnstallningFixtures.createAnstallning();
        var violations = validator.validate( anstallning );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_bisyssla_hasNoViolations()
    {
        Bisyssla bisyssla = AnstallningFixtures.createBisyssla();
        var violations = validator.validate( bisyssla );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_anstallning_canBeSerialized()
    {
        Anstallning anstallning = AnstallningFixtures.createAnstallning();
        assertDoesNotThrow( () -> mapper.writeValueAsString( anstallning ) );
    }

    @Test
    void valid_anstallning_canBeDeserialized() throws JsonProcessingException
    {
        Anstallning anstallning = AnstallningFixtures.createAnstallning();
        String anstallningJson = mapper.writeValueAsString( anstallning );
        assertDoesNotThrow( () -> mapper.readValue( anstallningJson, Anstallning.class ) );
        Anstallning deserializedAnstallning = mapper.readValue( anstallningJson, Anstallning.class );
        assertEquals( anstallning.getId(), deserializedAnstallning.getId() );
    }
}
