package yrkande;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.yrkande.Yrkande;
import se.fk.mimer.fixtures.yrkande.YrkandeFixtures;
import utils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class YrkandeValidationTest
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
    void valid_yrkan_hasNoViolations()
    {
        Yrkande yrkande = YrkandeFixtures.createYrkandeWithAllSakfragaStallningstaganden();
        var violations = validator.validate( yrkande );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_yrkande_canBeSerialized()
    {
        Yrkande yrkande = YrkandeFixtures.createYrkandeWithAllSakfragaStallningstaganden();
        assertDoesNotThrow( () -> mapper.writeValueAsString( yrkande ) );
    }

    @Test
    void valid_yrkande_canBeDeserialized() throws JsonProcessingException
    {
        Yrkande yrkande = YrkandeFixtures.createYrkandeWithAllSakfragaStallningstaganden();
        String yrkandeJson = mapper.writeValueAsString( yrkande );
        assertDoesNotThrow( () -> mapper.readValue( yrkandeJson, Yrkande.class ) );
        Yrkande deserializedYrkande = mapper.readValue( yrkandeJson, Yrkande.class );
        assertEquals( yrkande.getId(), deserializedYrkande.getId() );
        assertEquals( yrkande.getAvserIngang(), deserializedYrkande.getAvserIngang() );
    }
}
