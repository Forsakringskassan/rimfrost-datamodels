package se.fk.mimer.datamodel.stallningstagandeihandlaggningen;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.stallningstagandeihandlaggningen.StallningstagenKostnadFixtures;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenKostnad;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StallningstagenKostnadValidationTest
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
    void valid_kostnad_hasNoViolations()
    {
        StallningstagenKostnad kostnad = StallningstagenKostnadFixtures.createStallningstagenKostnad();
        var violations = validator.validate( kostnad );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_kostnad_canBeSerialized()
    {
        StallningstagenKostnad kostnad = StallningstagenKostnadFixtures.createStallningstagenKostnad();
        assertDoesNotThrow( () -> mapper.writeValueAsString( kostnad ) );
    }

    @Test
    void valid_kostnad_canBeDeserialized() throws JsonProcessingException
    {
        StallningstagenKostnad kostnad = StallningstagenKostnadFixtures.createStallningstagenKostnad();
        String kostnadJson = mapper.writeValueAsString( kostnad );
        assertDoesNotThrow( () -> mapper.readValue( kostnadJson, StallningstagenKostnad.class ) );
        StallningstagenKostnad deserializedKostnad = mapper.readValue( kostnadJson, StallningstagenKostnad.class );
        assertEquals( kostnad.getId(), deserializedKostnad.getId() );
    }
}
