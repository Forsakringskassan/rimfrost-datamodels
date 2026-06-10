package se.fk.mimer.datamodel.sakfragetyp;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.SakfragetypFixtures;
import se.fk.mimer.datamodel.produkt.sakfraga.Sakfragetyp;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SakfragetypValidationTest
{
    private static ValidatorFactory factory;
    private static Validator validator;
    private static ObjectMapper mapper = ObjectMapperProducer.getStaticObjectMapper();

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
    void valid_sakfragatyp_hasNoViolations() {
        Sakfragetyp typ = SakfragetypFixtures.createSakfragetyp();
        var violations = validator.validate( typ );
        assertTrue(violations.isEmpty(), () -> "Violations: " + violations);
    }

    @Test
    void valid_sakfragetyp_canBeSerialized()
    {
        Sakfragetyp typ = SakfragetypFixtures.createSakfragetyp();
        assertDoesNotThrow( () -> mapper.writeValueAsString( typ ) );
    }

    @Test
    void valid_sakfragetyp_canBeDeserialized() throws JsonProcessingException
    {
        Sakfragetyp typ = SakfragetypFixtures.createSakfragetyp();
        String typJson = mapper.writeValueAsString( typ );
        assertDoesNotThrow( () -> mapper.readValue( typJson, Sakfragetyp.class ) );
        Sakfragetyp deserializedTyp = mapper.readValue( typJson, Sakfragetyp.class );
        assertEquals( typ.getId(), deserializedTyp.getId() );
    }
}
