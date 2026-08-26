package fixtures.anvandare;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.anvandare.Anvandare;
import se.fk.mimer.datamodel.anvandare.ErbjudnaDatamangderClass;
import se.fk.mimer.datamodel.anvandare.ErbjudnaDatamangdsgrupperClass;
import se.fk.mimer.fixtures.AnvandareFixtures;
import testUtils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AnvandareValidationTest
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
    void valid_erbjudnaDatamangdsgrupper_hasNoViolations()
    {
        ErbjudnaDatamangdsgrupperClass ebg = AnvandareFixtures.createErbjudnaDatamangdsgrupper();
        var violations = validator.validate( ebg );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_erbjudnaDatamangder_hasNoViolations()
    {
        ErbjudnaDatamangderClass ebm = AnvandareFixtures.createErbjudnaDatamangder();
        var violations = validator.validate( ebm );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_anvandare_hasNoViolations()
    {
        Anvandare anv = AnvandareFixtures.createAnvandare();
        var violations = validator.validate( anv );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_anvandare_canBeSerialized()
    {
        Anvandare anv = AnvandareFixtures.createAnvandare();
        assertDoesNotThrow( () -> mapper.writeValueAsString( anv ) );
    }

    @Test
    void valid_anvandare_canBeDeserialized() throws JsonProcessingException
    {
        Anvandare anv = AnvandareFixtures.createAnvandare();
        String anvJson = mapper.writeValueAsString( anv );
        assertDoesNotThrow( () -> mapper.readValue( anvJson, Anvandare.class ) );
        Anvandare deserializedAnv = mapper.readValue( anvJson, Anvandare.class );
        assertEquals( Anvandare.class, deserializedAnv.getClass() );
        assertEquals( anv.getId(), deserializedAnv.getId() );
    }
}
