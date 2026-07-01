package fixtures.tjanstgoringitotalforsvaret;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.tjanstgoringitotalforsvaret.TjanstgoringITotalforsvaret;
import se.fk.mimer.fixtures.TjanstgoringFixtures;
import testUtils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TjanstgoringITotalforsvaretValidationTest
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
    void valid_tjanstgoring_hasNoViolations()
    {
        TjanstgoringITotalforsvaret tif = TjanstgoringFixtures.createTjanstgoringITotalforsvaret();
        var violations = validator.validate( tif );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_tjanstgoring_canBeSerialized()
    {
        TjanstgoringITotalforsvaret tif = TjanstgoringFixtures.createTjanstgoringITotalforsvaret();
        assertDoesNotThrow( () -> mapper.writeValueAsString( tif ) );
    }

    @Test
    void valid_tjanstgoring_canBeDeserialized() throws JsonProcessingException
    {
        TjanstgoringITotalforsvaret tif = TjanstgoringFixtures.createTjanstgoringITotalforsvaret();
        String tifJson = mapper.writeValueAsString( tif );
        assertDoesNotThrow( () -> mapper.readValue( tifJson, TjanstgoringITotalforsvaret.class ) );
        TjanstgoringITotalforsvaret deserializedTif = mapper.readValue( tifJson, TjanstgoringITotalforsvaret.class );
        assertEquals( tif.getId(), deserializedTif.getId() );
    }
}
