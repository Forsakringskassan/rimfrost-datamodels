package se.fk.mimer.datamodel.anvandare;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.anvandare.behorighet.Behorighetsroll;
import se.fk.mimer.datamodel.anvandare.behorighet.Yrkesroll;
import se.fk.mimer.datamodel.fixtures.BehorighetsFixtures;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class BehorighetsrollValidationTest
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
    void valid_behorighetsroll_hasNoViolations()
    {
        Behorighetsroll roll = BehorighetsFixtures.createBehorighetsroll();
        var violations = validator.validate( roll );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_yrkesroll_hasNoViolations()
    {
        Yrkesroll yrkesroll = BehorighetsFixtures.createYrkesroll();
        var violations = validator.validate( yrkesroll );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_behorighetsroll_canBeSerialized()
    {
        Behorighetsroll roll = BehorighetsFixtures.createBehorighetsroll();
        assertDoesNotThrow( () -> mapper.writeValueAsString( roll ) );
    }

    @Test
    void valid_behorighetsroll_canBeDeserialized() throws JsonProcessingException
    {
        Behorighetsroll roll = BehorighetsFixtures.createBehorighetsroll();
        String rollJson = mapper.writeValueAsString( roll );
        assertDoesNotThrow( () -> mapper.readValue( rollJson, Behorighetsroll.class ) );
        Behorighetsroll deserializedRoll = mapper.readValue( rollJson, Behorighetsroll.class );
        assertEquals( Behorighetsroll.class, deserializedRoll.getClass() );
        assertEquals( roll.getId(), deserializedRoll.getId() );
    }

    @Test
    void valid_yrkesroll_canBeSerialized()
    {
        Yrkesroll yrkesroll = BehorighetsFixtures.createYrkesroll();
        assertDoesNotThrow( () -> mapper.writeValueAsString( yrkesroll ) );
    }

    @Test
    void valid_yrkesroll_canBeDeserialized() throws JsonProcessingException
    {
        Yrkesroll yrkesroll = BehorighetsFixtures.createYrkesroll();
        String rollJson = mapper.writeValueAsString( yrkesroll );
        assertDoesNotThrow( () -> mapper.readValue( rollJson, Yrkesroll.class ) );
        Yrkesroll deserializedRoll = mapper.readValue( rollJson, Yrkesroll.class );
        assertEquals( Yrkesroll.class, deserializedRoll.getClass() );
        assertEquals( yrkesroll.getId(), deserializedRoll.getId() );
    }
}
