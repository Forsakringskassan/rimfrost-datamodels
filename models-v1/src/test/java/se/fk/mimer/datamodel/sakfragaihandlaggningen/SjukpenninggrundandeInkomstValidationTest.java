package se.fk.mimer.datamodel.sakfragaihandlaggningen;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.sakfragaihandlaggningen.SjukpenninggrundandeInkomstFixtures;
import se.fk.mimer.datamodel.sakfragastallningstagande.sakfragaihandlaggningen.medanknytningtillformaner.SjukpenninggrundandeInkomst;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SjukpenninggrundandeInkomstValidationTest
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
    void valid_sgi_hasNoViolations()
    {
        SjukpenninggrundandeInkomst sgi = SjukpenninggrundandeInkomstFixtures.createSjukpenninggrundandeInkomst();
        var violations = validator.validate( sgi );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_sgi_canBeSerialized()
    {
        SjukpenninggrundandeInkomst sgi = SjukpenninggrundandeInkomstFixtures.createSjukpenninggrundandeInkomst();
        assertDoesNotThrow( () -> mapper.writeValueAsString( sgi ) );
    }

    @Test
    void valid_sgi_canBeDeserialized() throws JsonProcessingException
    {
        SjukpenninggrundandeInkomst sgi = SjukpenninggrundandeInkomstFixtures.createSjukpenninggrundandeInkomst();
        String sgiJson = mapper.writeValueAsString( sgi );
        assertDoesNotThrow( () -> mapper.readValue( sgiJson, SjukpenninggrundandeInkomst.class ) );
        SjukpenninggrundandeInkomst deserializedSgi = mapper.readValue( sgiJson, SjukpenninggrundandeInkomst.class );
        assertEquals( sgi.getId(), deserializedSgi.getId() );
    }
}
