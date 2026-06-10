package se.fk.mimer.datamodel.stallningstagande;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.StallningstagandeFixtures;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.Stallningstagande;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StallningstagandeValidationTest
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
    void valid_stallningstagande_hasNoViolations()
    {
        Stallningstagande stall = StallningstagandeFixtures.createStallningstagande();
        var violations = validator.validate( stall );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_stallningstagande_canBeSerialized()
    {
        Stallningstagande stall = StallningstagandeFixtures.createStallningstagande();
        assertDoesNotThrow( () -> mapper.writeValueAsString( stall ) );
    }

    @Test
    void valid_stallningstagande_canBeDeserialized() throws JsonProcessingException
    {
        Stallningstagande stall = StallningstagandeFixtures.createStallningstagande();
        String stallJson = mapper.writeValueAsString( stall );
        assertDoesNotThrow( () -> mapper.readValue( stallJson, Stallningstagande.class ) );
        Stallningstagande deserializedStall = mapper.readValue( stallJson, Stallningstagande.class );
        assertEquals( deserializedStall.getId(), stall.getId() );
    }
}
