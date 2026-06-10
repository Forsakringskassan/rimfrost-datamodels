package se.fk.mimer.datamodel.ingang;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.IngangFixtures;
import se.fk.mimer.datamodel.produkt.ingang.Ingang;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IngangValidationTest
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
    void valid_ingang_hasNoViolations()
    {
        Ingang ingang = IngangFixtures.createIngang();
        var violations = validator.validate( ingang );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_ingang_canBeSerialized()
    {
        Ingang ingang = IngangFixtures.createIngang();
        assertDoesNotThrow( () -> mapper.writeValueAsString( ingang ) );
    }

    @Test
    void valid_ingang_canBeDeserialized() throws JsonProcessingException
    {
        Ingang ingang = IngangFixtures.createIngang();
        String ingangJson = mapper.writeValueAsString( ingang );
        assertDoesNotThrow( () -> mapper.readValue( ingangJson, Ingang.class ) );
        Ingang deserializedIngang = mapper.readValue( ingangJson, Ingang.class );
        assertEquals( ingang.getId(), deserializedIngang.getId() );
    }
}
