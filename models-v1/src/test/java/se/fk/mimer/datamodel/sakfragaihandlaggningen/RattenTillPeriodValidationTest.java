package se.fk.mimer.datamodel.sakfragaihandlaggningen;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.sakfragaihandlaggningen.RattenTillPeriodFixtures;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.somgerrattentill.RattenTillPeriod;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RattenTillPeriodValidationTest
{
    private static ValidatorFactory factory;
    private static Validator validator;
    ObjectMapper mapper = ObjectMapperProducer.getStaticObjectMapper();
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
    void valid_rattenTillPeriod_hasNoViolations()
    {
        RattenTillPeriod ratt = RattenTillPeriodFixtures.createRattenTillPeriod();
        var violations = validator.validate( ratt );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_rattenTillPeriod_canBeSerialized()
    {
        RattenTillPeriod ratt = RattenTillPeriodFixtures.createRattenTillPeriod();
        assertDoesNotThrow( () -> mapper.writeValueAsString( ratt ) );
    }

    @Test
    void valid_rattenTillPeriod_canBeDeserialized() throws JsonProcessingException
    {
        RattenTillPeriod ratt = RattenTillPeriodFixtures.createRattenTillPeriod();
        String rattJson = mapper.writeValueAsString( ratt );
        assertDoesNotThrow( () -> mapper.readValue( rattJson, RattenTillPeriod.class ) );
        RattenTillPeriod deserializedRatt = mapper.readValue( rattJson, RattenTillPeriod.class );
        assertEquals( ratt.getId(), deserializedRatt.getId() );
    }
}
