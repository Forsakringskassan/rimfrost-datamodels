package se.fk.mimer.datamodel.roll;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.RollIResultatetFixtures;
import se.fk.mimer.datamodel.fixtures.yrkande.RollIYrkandeFixtures;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;
import se.fk.mimer.datamodel.yrkande.roller.RollIResultatet;
import se.fk.mimer.datamodel.yrkande.roller.RollIYrkande;
import se.fk.mimer.datamodel.yrkande.roller.Yrkanderoll;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RollClassesValidationTest
{
    private static ValidatorFactory factory;
    private static Validator validator;
    private final static ObjectMapper mapper = ObjectMapperProducer.getStaticObjectMapper();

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
    void valid_rollIYrkande_hasNoViolations()
    {
        RollIYrkande roll = RollIYrkandeFixtures.createRollIYrkande();
        var violations = validator.validate( roll );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_rollIResultatet_hasNoViolations()
    {
        RollIResultatet roll = RollIResultatetFixtures.createRollIResultatet();
        var violations = validator.validate( roll );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_yrkanderoll_hasNoViolations()
    {
        Yrkanderoll roller = RollIYrkandeFixtures.createYrkanderoll();
        var violations = validator.validate( roller );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_rollIYrkande_canBeSerialized()
    {
        RollIYrkande roll = RollIYrkandeFixtures.createRollIYrkande();
        assertDoesNotThrow( () -> mapper.writeValueAsString( roll ) );
    }

    @Test
    void valid_rollIResultatet_canBeSerialized()
    {
        RollIResultatet roll = RollIResultatetFixtures.createRollIResultatet();
        assertDoesNotThrow( () -> mapper.writeValueAsString( roll ) );
    }

    @Test
    void valid_yrkanderoll_canBeSerialized()
    {
        Yrkanderoll roll = RollIYrkandeFixtures.createYrkanderoll();
        assertDoesNotThrow( () -> mapper.writeValueAsString( roll ) );
    }

    @Test
    void valid_rollIYrkandet_canBeDeserialized() throws JsonProcessingException
    {
        RollIYrkande roll = RollIYrkandeFixtures.createRollIYrkande();
        String rollJson = mapper.writeValueAsString( roll );
        assertDoesNotThrow( () -> mapper.readValue( rollJson, RollIYrkande.class ) );
        RollIYrkande deserializedRoll = mapper.readValue( rollJson, RollIYrkande.class );
        assertEquals( roll.getId(), deserializedRoll.getId() );
    }

    @Test
    void valid_rollIResultatet_canBeDeserialized() throws JsonProcessingException
    {
        RollIResultatet roll = RollIResultatetFixtures.createRollIResultatet();
        String rollJson = mapper.writeValueAsString( roll );
        assertDoesNotThrow( () -> mapper.readValue( rollJson, RollIResultatet.class ) );
        RollIResultatet deserializedRoll = mapper.readValue( rollJson, RollIResultatet.class );
        assertEquals( roll.getId(), deserializedRoll.getId() );
    }

    @Test
    void valid_yrkanderoll_canBeDeserialized() throws JsonProcessingException
    {
        Yrkanderoll roll = RollIYrkandeFixtures.createYrkanderoll();
        String rollJson = mapper.writeValueAsString( roll );
        assertDoesNotThrow( () -> mapper.readValue( rollJson, Yrkanderoll.class ) );
        Yrkanderoll deserializedRoll = mapper.readValue( rollJson, Yrkanderoll.class );
        assertEquals( roll.getId(), deserializedRoll.getId() );
    }
}
