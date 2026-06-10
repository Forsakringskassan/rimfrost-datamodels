package se.fk.mimer.datamodel.stallningstagandeihandlaggningen;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.stallningstagandeihandlaggningen.StallningstagenInkomstFixtures;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenInkomst;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StallningstagenInkomstValidationTest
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
    void valid_stallningstagenInkomst_hasNoViolations()
    {
        StallningstagenInkomst inkomst = StallningstagenInkomstFixtures.createInkomst();
        var violations = validator.validate( inkomst );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_stallningstagenInkomst_canBeSerialized()
    {
        StallningstagenInkomst inkomst = StallningstagenInkomstFixtures.createInkomst();
        assertDoesNotThrow( () -> mapper.writeValueAsString( inkomst ) );
    }

    @Test
    void valid_stallningstagenInkomst_canBeDeserialized() throws JsonProcessingException
    {
        StallningstagenInkomst inkomst = StallningstagenInkomstFixtures.createInkomst();
        String inkomstJson = mapper.writeValueAsString( inkomst );
        assertDoesNotThrow( () -> mapper.readValue( inkomstJson, StallningstagenInkomst.class ) );
        StallningstagenInkomst deserializedInkomst = mapper.readValue( inkomstJson, StallningstagenInkomst.class );
        assertEquals( inkomst.getId(), deserializedInkomst.getId() );
    }
}
