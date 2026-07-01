package fixtures.produkt;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.produkt.Produkt;
import se.fk.mimer.fixtures.ProduktFixtures;
import testUtils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ProduktValidationTest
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
    void valid_produkt_hasNoViolations()
    {
        Produkt produkt = ProduktFixtures.createProdukt();
        var violations = validator.validate( produkt );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_produkt_canBeSerialized()
    {
        Produkt produkt = ProduktFixtures.createProdukt();
        assertDoesNotThrow( () -> mapper.writeValueAsString( produkt ) );
    }

    @Test
    void valid_produkt_canBeDeserialized() throws JsonProcessingException
    {
        Produkt produkt = ProduktFixtures.createProdukt();
        String produktJson = mapper.writeValueAsString( produkt );
        assertDoesNotThrow( () -> mapper.readValue( produktJson, Produkt.class ) );
        Produkt deserializedProdukt = mapper.readValue( produktJson, Produkt.class );
        assertEquals( produkt.getId(), deserializedProdukt.getId() );
    }
}
