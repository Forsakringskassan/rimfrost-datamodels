package se.fk.mimer.datamodel.stallningstagandeihandlaggningen;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import se.fk.mimer.datamodel.fixtures.stallningstagandeihandlaggningen.StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormanerFixtures;
import se.fk.mimer.datamodel.sakfragastallningstagande.stallningstaganden.StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner;
import se.fk.mimer.datamodel.utils.ObjectMapperProducer;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormanerValidationTest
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
        StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner kfvb =
                StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormanerFixtures.createStallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner();
        var violations = validator.validate( kfvb );
        assertTrue( violations.isEmpty(), () -> "Violations: " + violations );
    }

    @Test
    void valid_kfvb_canBeSerialized()
    {
        StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner kfvb =
                StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormanerFixtures.createStallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner();
        assertDoesNotThrow( () -> mapper.writeValueAsString( kfvb ) );
    }

    @Test
    void valid_kfvb_canBeDeserialized() throws JsonProcessingException
    {
        StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner kfvb =
                StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormanerFixtures.createStallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner();
        String kfvbJson = mapper.writeValueAsString( kfvb );
        assertDoesNotThrow( () -> mapper.readValue( kfvbJson,
                StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner.class ) );
        StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner deserializedKfvb
                = mapper.readValue( kfvbJson,
                StallningstagenKvalificeringEllerUndantagenKvalificeringForVissaBosattningsbaseradeFormaner.class );
        assertEquals( kfvb.getId(), deserializedKfvb.getId() );
    }
}
