package fixtures.inkomst;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.inkomst.Inkomst;
import se.fk.mimer.datamodel.inkomst.InkomstAvKapital;
import se.fk.mimer.datamodel.inkomst.InkomstAvNaringsverksamhet;
import se.fk.mimer.datamodel.inkomst.InkomstAvTjanst;
import se.fk.mimer.fixtures.inkomst.InkomstFixtures;
import testUtils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InkomstValidationTest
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
    void valid_inkomstAvKapital_hasNoVioltaions()
    {
        InkomstAvKapital iak = InkomstFixtures.createInkomstAvKapital();
        var violations = validator.validate( iak );
        assertTrue( violations.isEmpty(), () -> "Violtaions: " + violations );
    }
    @Test
    void valid_inkomstAvNaringsverksamhet_hasNoVioltaions()
    {
        InkomstAvNaringsverksamhet ian = InkomstFixtures.createInkomstAvNaringsverksamhet();
        var violations = validator.validate( ian );
        assertTrue( violations.isEmpty(), () -> "Violtaions: " + violations );
    }
    @Test
    void valid_inkomstAvTjanst_hasNoVioltaions()
    {
        InkomstAvTjanst iat = InkomstFixtures.createInkomstAvTjanst();
        var violations = validator.validate( iat );
        assertTrue( violations.isEmpty(), () -> "Violtaions: " + violations );
    }

    @Test
    void valid_inkomstAvTjanst_canBeSerialized()
    {
        InkomstAvTjanst iat = InkomstFixtures.createInkomstAvTjanst();
        assertDoesNotThrow( () -> mapper.writeValueAsString( iat ) );
    }

    @Test
    void validInkomstAvTjanst_canBeDeserialized() throws JsonProcessingException
    {
        InkomstAvTjanst iat = InkomstFixtures.createInkomstAvTjanst();
        String iatJson = mapper.writeValueAsString( iat );
        assertDoesNotThrow( () -> mapper.readValue( iatJson, InkomstAvTjanst.class ) );
        InkomstAvTjanst deserializedIat = (InkomstAvTjanst) mapper.readValue( iatJson, Inkomst.class );
        assertInstanceOf( InkomstAvTjanst.class, deserializedIat );
        assertEquals( iat.getId(), deserializedIat.getId() );
    }

    //SpecificeradErsattningsperiod

    //Ersattningsrad

    //UtbetaldAllmanErsattning

    //UtebetaldAllmanErsattningsrad
}
