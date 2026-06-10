package se.fk.mimer.datamodel.uppgift;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.handlaggning.UppgiftFixtures;
import se.fk.mimer.datamodel.handlaggning.uppgift.Uppgift;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UppgiftValidationTest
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
    void valid_uppgift_hasNoViolations()
    {
        Uppgift uppgift = UppgiftFixtures.createUppgift();
        var violations = validator.validate( uppgift );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_uppgift_canBeSerialized()
    {
        Uppgift uppgift = UppgiftFixtures.createUppgift();
        assertDoesNotThrow( () -> mapper.writeValueAsString( uppgift ) );
    }

    @Test
    void valid_uppgift_canBeDeserialized() throws JsonProcessingException
    {
        Uppgift uppgift = UppgiftFixtures.createUppgift();
        String uppgiftJson = mapper.writeValueAsString( uppgift );
        assertDoesNotThrow( () -> mapper.readValue( uppgiftJson, Uppgift.class ) );
        Uppgift deserializedUppgift = mapper.readValue( uppgiftJson, Uppgift.class );
        assertEquals( uppgift.getId(), deserializedUppgift.getId() );
    }
}
