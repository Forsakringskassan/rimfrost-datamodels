package fixtures.stallningstagandeihandlaggningen;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner;
import se.fk.mimer.fixtures.stallningstagandeihandlaggningen.StallningstagenKvalificeringForVissaBosattningsbaseradeFormanerFixtures;
import testUtils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StallningstagenKvalificeringForVissaBosattningsbaseradeFormanerValidationTest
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
    void valid_kfvb_hasNoViolations()
    {
        StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner kfvb =
                StallningstagenKvalificeringForVissaBosattningsbaseradeFormanerFixtures.createStallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner();
        var violations = validator.validate( kfvb );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_kfvb_canBeSerialized()
    {
        StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner kfvb =
                StallningstagenKvalificeringForVissaBosattningsbaseradeFormanerFixtures.createStallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner();
        assertDoesNotThrow( () -> mapper.writeValueAsString( kfvb ) );
    }

    @Test
    void valid_kfvb_canBeDeserialized() throws JsonProcessingException
    {
        StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner kfvb =
                StallningstagenKvalificeringForVissaBosattningsbaseradeFormanerFixtures.createStallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner();
        String kfvbJson = mapper.writeValueAsString( kfvb );
        assertDoesNotThrow( () -> mapper.readValue( kfvbJson,
                StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner.class ) );
        StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner deserializedKfvb
                = mapper.readValue( kfvbJson,
                StallningstagenKvalificeringForVissaBosattningsbaseradeFormaner.class );
        assertEquals( kfvb.getId(), deserializedKfvb.getId() );
    }
}
