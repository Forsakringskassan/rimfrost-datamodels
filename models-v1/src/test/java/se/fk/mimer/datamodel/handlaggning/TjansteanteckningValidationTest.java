package se.fk.mimer.datamodel.handlaggning;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.handlaggning.TjansteanteckningFixtures;
import se.fk.mimer.datamodel.handlaggning.uppgift.Tjansteanteckning;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TjansteanteckningValidationTest
{
    private static ValidatorFactory factory;
    private static Validator validator;
    private static ObjectMapper mapper = ObjectMapperProducer.getStaticObjectMapper();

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
    void valid_tjansteanteckning_hasNoViolations()
    {
        Tjansteanteckning tjansteanteckning = TjansteanteckningFixtures.createTjansteanteckning();
        var violations = validator.validate( tjansteanteckning );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_tjansteanteckning_canBeSerialized()
    {
        Tjansteanteckning tjansteanteckning = TjansteanteckningFixtures.createTjansteanteckning();
        assertDoesNotThrow( () -> mapper.writeValueAsString( tjansteanteckning ) );
    }

    @Test
    void valid_tjansteanteckning_canBeDeserialized() throws JsonProcessingException
    {
        Tjansteanteckning tjansteanteckning = TjansteanteckningFixtures.createTjansteanteckning();
        String tjansteanteckningJson = mapper.writeValueAsString( tjansteanteckning );
        assertDoesNotThrow( () -> mapper.readValue( tjansteanteckningJson, Tjansteanteckning.class ) );
        Tjansteanteckning deserializedTjansteanteckning = mapper.readValue( tjansteanteckningJson, Tjansteanteckning.class );
        assertEquals( tjansteanteckning.getId(), deserializedTjansteanteckning.getId() );
    }
}
